# Conversor de monedas 💱

Proyecto Java sencillo que convierte entre varias monedas usando una API pública de tasas de cambio.

## Funcionalidades implementadas en el código

- Interfaz de usuario por consola
  - Muestra un menú con opciones para convertir entre pares de monedas (USD, ARS, BOB, BRL, CLP, COP) y una opción para salir.

- Selección de pares de divisas
  - Define las opciones disponibles en el menú y mapea la opción numérica a un par (from -> to). Por ejemplo:
    - 1: USD -> ARS
    - 2: ARS -> USD
    - 3: USD -> BOB
    - 4: BOB -> USD
    - 5: USD -> BRL
    - 6: BRL -> USD
    - 7: USD -> CLP
    - 8: CLP -> USD
    - 9: USD -> COP
    - 10: COP -> USD

- Consulta de tasa de cambio en tiempo real
  - Realiza una petición HTTP a la API de exchangerate-api (v6) para obtener la tasa de conversión entre dos monedas.

- Cálculo del monto convertido
  - Multiplica la tasa de cambio por la cantidad ingresada para obtener el total convertido.

## Requisitos

- Java 11 o superior (usa java.net.http.HttpClient que llegó en Java 11).
- Conexión a Internet para consultar la API de tasas de cambio.
- (Opcional) Maven para compilar y ejecutar el proyecto.

## Cómo compilar y ejecutar

1. Compilar con Maven (desde la raíz del proyecto):

```bash
mvn compile
```