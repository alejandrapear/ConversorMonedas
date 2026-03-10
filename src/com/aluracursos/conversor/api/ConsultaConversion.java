package com.aluracursos.conversor.api;

import com.aluracursos.conversor.modelos.TasaCambio;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class ConsultaConversion {
    public TasaCambio buscaTasa(String monedaBase, String monedaDestino) {

        String apiKey = System.getenv("EXCHANGE_RATE_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("""
                    Para usar este conversor necesitas tu propia API key ExchangeRate-API.
                    1. Registrate gratis en https://www.exchangerate-api.com/
                    2. Una vez que tengas tu clave configura la variable de entorno EXCHANGE_RATE_API_KEY.
                      En Windows (CMD como administrador):
                      setx EXCHANGE_RATE_API_KEY "tu_clave_aqui"
                    """);
            throw new RuntimeException("Error: La variable de entorno EXCHANGE_RATE_API_KEY no esta configurada");
        }
        String direccion = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + monedaBase + "/" + monedaDestino;
        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest solicitud = HttpRequest.newBuilder().uri(URI.create(direccion)).build();

        try {
            HttpResponse<String> respuesta = cliente.send(solicitud,HttpResponse.BodyHandlers.ofString());

            Gson gson = new Gson();

            TasaCambio tasa = gson.fromJson(respuesta.body(), TasaCambio.class);

            return tasa;


        }catch (Exception e) {
            throw new RuntimeException("No se pudo obtener la tasa de cambio: " + e.getMessage());

        }

}


}