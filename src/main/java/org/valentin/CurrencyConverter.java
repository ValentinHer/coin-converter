package org.valentin;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
* Esta clase hace un llamado a la API de conversor de divisas, obteniendo el valor de la divisa
 * requerida.
*
* @author Valentin
* @version 1.0
*/

public class CurrencyConverter {
    /**
     * @param currencyFromExchange divisa del cual se hará el intercambio de moneda.
     * @param currencyToExchange divisa que se obtendrá para el intercambio de moneda.
     * @return valor de la divisa currencyToExchange.
     * */
    public static double getConversionRates (String currencyFromExchange, String currencyToExchange) {
        HttpClient client = HttpClient.newHttpClient();

        URI uri = URI.create("https://v6.exchangerate-api.com/v6/381590da2f3abfcf234a40d4/latest/" + currencyFromExchange);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject jsonObject = JsonParser.parseString(response.body()).getAsJsonObject();

            client.close();
            return jsonObject.get("conversion_rates").getAsJsonObject().get(currencyToExchange).getAsDouble();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
