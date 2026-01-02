package org.valentin;

public class UserInterface {
    public static void showInterface () {
        System.out.println("""
                    *******************************************
                    Bienvenido/a al conversor de monedas
                    
                    Escoge una opción válida:
                    1.- Dolar a peso argentino.
                    2.- Peso argentino a Dolar.
                    3.- Dolar a boliviano.
                    4.- Boliviano a Dolar.
                    5.- Dolar a real brasileño.
                    6.- Real brasileño a Dolar.
                    7.- Dolar a peso chileno.
                    8.- Peso chileno a Dolar.
                    9.- Dolar a peso colombiano.
                    10.- Peso colombiano a Dolar.
                    0.- Salir
                    *******************************************
                    """);
    }
}
