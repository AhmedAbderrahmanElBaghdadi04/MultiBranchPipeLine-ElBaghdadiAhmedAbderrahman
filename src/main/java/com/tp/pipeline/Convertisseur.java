package com.tp.pipeline;

/**
 * Nouvelle fonctionnalité développée sur la branche feature/convertisseur :
 * conversion de températures.
 */
public class Convertisseur {

    public double celsiusVersFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public double fahrenheitVersCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
}
