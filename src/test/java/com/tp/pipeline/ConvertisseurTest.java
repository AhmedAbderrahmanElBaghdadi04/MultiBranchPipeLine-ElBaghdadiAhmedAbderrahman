package com.tp.pipeline;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConvertisseurTest {

    private final Convertisseur conv = new Convertisseur();

    @Test
    void testCelsiusVersFahrenheit() {
        assertEquals(212.0, conv.celsiusVersFahrenheit(100), 0.001);
    }

    @Test
    void testFahrenheitVersCelsius() {
        assertEquals(0.0, conv.fahrenheitVersCelsius(32), 0.001);
    }
}
