package org.valentin;

import java.util.HashMap;
import java.util.Map;

/**
 * Muestra las opciones disponibles dentro de la app.
 *
 * @author Valentin
 * @version 1.0
 * */

public class CurrencyOptions {
    private static final Map<String, String> currencies = new HashMap<>();

    /**
     * @param option número entero del cual se obtiene un Map con las divisas de intercambio.
     * @return Map con las divisas de intercambio.
     * */
    public static Map<String, String> getCurrencies (int option) {
        currencies.clear();

        switch (option) {
            case 1:
                currencies.put("USD", "ARS");
                return currencies;
            case 2:
                currencies.put("ARS", "USD");
                return currencies;
            case 3:
                currencies.put("USD", "BOB");
                return currencies;
            case 4:
                currencies.put("BOB", "USD");
                return currencies;
            case 5:
                currencies.put("USD", "BRL");
                return currencies;
            case 6:
                currencies.put("BRL", "USD");
                return currencies;
            case 7:
                currencies.put("USD", "CLP");
                return currencies;
            case 8:
                currencies.put("CLP", "USD");
                return currencies;
            case 9:
                currencies.put("USD", "COP");
                return currencies;
            case 10:
                currencies.put("COP", "USD");
                return currencies;
            default:
                System.out.println("Elija una opción válida");
        }

        return null;
    }
}
