/**
 * Holds the temperature conversion formulas so they can be tested on their own.
 */
public class TemperatureConverter {

    private static final double FAHRENHEIT_FREEZING_POINT = 32.0;
    private static final double FAHRENHEIT_PER_CELSIUS = 9.0 / 5.0;
    private static final double KELVIN_OFFSET = 273.15;

    private TemperatureConverter() {
        // Utility class: only static methods, so no objects are needed.
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return celsius * FAHRENHEIT_PER_CELSIUS + FAHRENHEIT_FREEZING_POINT;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_FREEZING_POINT) / FAHRENHEIT_PER_CELSIUS;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }
}
