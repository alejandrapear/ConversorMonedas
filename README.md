# Conversor de Monedas - Challenge ONE

![Java](https://img.shields.io/badge/Java-21-blue)
![Status](https://img.shields.io/badge/Status-Completado-green)

## 📝 Descripción
Aplicación de consola desarrollada en Java que permite convertir divisas utilizando la **ExchangeRate-API** en tiempo real.

## 🚀 Funcionalidades
- ✅ Conversión entre 6 monedas: ARS, BOB, BRL, CLP, MXN, USD
- ✅ Conexión a API externa con HttpClient
- ✅ Procesamiento de JSON con Gson
- ✅ Manejo de excepciones
- ✅ Menú interactivo con validaciones

## 🛠️ Tecnologías utilizadas
- Java 21
- IntelliJ IDEA
- Gson 2.13.2
- ExchangeRate-API

## 📦 Cómo usar
1. Clona el repositorio
2. Abre el proyecto en IntelliJ
3. Agrega tu API Key en `ConsultaConversion.java`
4. Ejecuta `MenuPrincipal.java`

## 🔑 Configuración de la API Key

Este proyecto utiliza ExchangeRate-API. Necesitas tu propia clave:

1. Regístrate gratis en [ExchangeRate-API](https://www.exchangerate-api.com/)
2. Obtén tu API Key por email
3. Configura la variable de entorno:

### En Windows (recomendado)
```bash
setx EXCHANGE_RATE_API_KEY "tu_api_key_aqui"
```
(Reinicia IntelliJ después de ejecutar este comando)

## 📌 Autor
Alejandra Perez - https://github.com/alejandrapear

## 📄 Licencia
Este proyecto es parte del programa ONE - Oracle Next Education