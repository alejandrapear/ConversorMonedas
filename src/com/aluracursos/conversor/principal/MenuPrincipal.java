package com.aluracursos.conversor.principal;

import com.aluracursos.conversor.api.ConsultaConversion;
import com.aluracursos.conversor.modelos.Moneda;
import com.aluracursos.conversor.modelos.TasaCambio;
import java.util.Scanner;


public class MenuPrincipal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ConsultaConversion consulta = new ConsultaConversion();
        int opcion;

        System.out.println("****************************************");
        System.out.println("Bienvenido al Conversor de Divisas");
        System.out.println("****************************************");

        do {
            System.out.println("\nSeleccione la moneda de origen: ");
            mostrarMenuMonedas();//Despliega la lista de opciones

            System.out.println("Digite el numero de la opcion con la moneda de origen");
            opcion = teclado.nextInt();
            teclado.nextLine();
            //Si se elige 0, saldra del conversor
            if (opcion == 0) break;

            if (opcion < 1 || opcion > Moneda.values().length) {
                System.out.println("Opcion no valida,lee con cuidado las opciones e intenta nuevamente");
                continue;
            }

            Moneda monedaBase = Moneda.values()[opcion - 1];
            System.out.println("Moneda origen seleccionada: " + monedaBase);//mostramos la moneda seleccionada para verificar

            System.out.println("Seleccione la moneda de destino: ");
            mostrarMenuMonedas();//Despliega la lista de opciones
            System.out.println("Digite el numero de la opcion con la moneda de destino ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            if (opcion == 0) break;
            if (opcion < 1 || opcion > Moneda.values().length) {
                System.out.println("Opcion no valida, lea una vez mas e intentelo de nuevo");
                continue;
            }
            Moneda monedaDestino = Moneda.values()[opcion - 1];
            System.out.println("Moneda destino seleccionada: " + monedaDestino);

            if (monedaBase == monedaDestino) {
                System.out.println("\nLa moneda de origen y destino deben ser diferentes, intente nuevamente");
                continue;
            }

            //Solicitamos el monto que convertiremos
            System.out.println("\nIngrese el monto a convertir: ");
            double monto = teclado.nextDouble();
            teclado.nextLine();

            try {
                TasaCambio tasa = consulta.buscaTasa(monedaBase.name(), monedaDestino.name());

                double resultado = monto * tasa.conversion_rate();

                //mostraremos el resultado y las equivalencias de las monedas seleccionadas
                System.out.println("\nConversion realizada con exito!!!");
                //reducimos a dos decimales
                System.out.printf("%.2f %s equivalen a %.2f %s%n", monto, monedaBase.name(), resultado, monedaDestino.name());
                System.out.println("Tasa utilizada; 1 " + monedaBase.name() + "=" + tasa.conversion_rate() + " " + monedaDestino.name());

            } catch (Exception e) {
                System.out.println("Error al realizar la conversion: " + e.getMessage());

            }
            System.out.println("\n¿Desea realizar otra conversion?");
            System.out.println("1. Si");
            System.out.println("0. No, salir");
            System.out.println("Digite la opcion elegida: ");
            opcion = teclado.nextInt();
            teclado.nextLine();
        } while (opcion != 0);//hasta que no eleccione la opcion 0 no saldra del conversor
        System.out.println("\nFinalizando el programa.¡Gracias por usar nuestros servicios!");
        teclado.close();
    }

        private static void mostrarMenuMonedas() {
            for (Moneda moneda : Moneda.values()) {
                System.out.println((moneda.ordinal() + 1) + ". " + moneda);
            }
            System.out.println("0. Salir");
        }

}
