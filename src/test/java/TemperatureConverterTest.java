import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TemperatureConverterTest {

    private static final double TOLERANCE = 0.001;

    // ----- Celsius to Fahrenheit -----

    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(32.0, TemperatureConverter.convertCelsiusToFahrenheit(0.0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(212.0, TemperatureConverter.convertCelsiusToFahrenheit(100.0), TOLERANCE);
    }

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(14.0, TemperatureConverter.convertCelsiusToFahrenheit(-10.0), TOLERANCE);
    }

    // ----- Fahrenheit to Celsius -----

    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(0.0, TemperatureConverter.convertFahrenheitToCelsius(32.0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(100.0, TemperatureConverter.convertFahrenheitToCelsius(212.0), TOLERANCE);
    }

    @Test
    void convertsBodyTemperatureToCelsius() {
        assertEquals(37.0, TemperatureConverter.convertFahrenheitToCelsius(98.6), TOLERANCE);
    }

    // ----- Celsius to Kelvin -----

    @Test
    void convertsFreezingPointToKelvin() {
        assertEquals(273.15, TemperatureConverter.convertCelsiusToKelvin(0.0), TOLERANCE);
    }

    @Test
    void convertsBoilingPointToKelvin() {
        assertEquals(373.15, TemperatureConverter.convertCelsiusToKelvin(100.0), TOLERANCE);
    }

    // ----- Edge cases (bonus) -----

    @Test
    void convertsAbsoluteZeroToZeroKelvin() {
        assertEquals(0.0, TemperatureConverter.convertCelsiusToKelvin(-273.15), TOLERANCE);
    }

    @Test
    void minusFortyIsSameInCelsiusAndFahrenheit() {
        assertEquals(-40.0, TemperatureConverter.convertCelsiusToFahrenheit(-40.0), TOLERANCE);
        assertEquals(-40.0, TemperatureConverter.convertFahrenheitToCelsius(-40.0), TOLERANCE);
    }

    @Test
    void convertsAbsoluteZeroToFahrenheit() {
        assertEquals(-459.67, TemperatureConverter.convertCelsiusToFahrenheit(-273.15), TOLERANCE);
    }

    @Test
    void convertingToFahrenheitAndBackGivesOriginalValue() {
        double original = 25.5;
        double fahrenheit = TemperatureConverter.convertCelsiusToFahrenheit(original);
        assertEquals(original, TemperatureConverter.convertFahrenheitToCelsius(fahrenheit), TOLERANCE);
    }
}
