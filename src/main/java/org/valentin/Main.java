package org.valentin;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 1;

        while (count !=  0) {
            // Mostrar opciones
            UserInterface.showInterface();

            int option = input.nextInt();

            // Validar opción ingresada
            if (option == 0) break;
            if (option < 0 || option > 10) {
                System.out.println("\nIngrese una opción válida");
                continue;
            }

            String currencyFrom = "";
            String currencyTo = "";

            Map<String, String> currencies = CurrencyOptions.getCurrencies(option);

            // Recorrer Map con llave => valor para realizar el cambio de moneda y
            // guardarlos en variables
            for (Map.Entry<String, String> currency : currencies.entrySet()) {
                currencyFrom = currency.getKey();
                currencyTo = currency.getValue();
            }

            // Obtener valor de la divisa
            double currencyValue = CurrencyConverter.getConversionRates(currencyFrom, currencyTo);

            System.out.println("\nIngresa la cantidad que quieres intercambiar:");
            double amount = input.nextDouble();

            // Calcular cantidad total del intercambio en base a la divisa
            double total = CoinCalculator.getAmountFromCurrency(currencyValue, amount);

            System.out.println("\n Total del cambio: " + total);

            count = option;
        }

    }
}