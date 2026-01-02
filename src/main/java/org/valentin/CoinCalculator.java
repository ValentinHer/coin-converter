package org.valentin;

/**
 * Calculadora de cantidades en base a la divisa
 *
 * @author Valentin
 * @version 1.0
 * */
public class CoinCalculator {

    /**
     * @param currencyValue valor de la divisa del cual se hará el cálculo.
     * @param amount cantidad que se quiere calcular.
     * @return cantidad calculada en base al currencyValue y al amount.
     * */
    public static double getAmountFromCurrency (double currencyValue, double amount) {
        return currencyValue * amount;
    }
}
