public class TemperatureConverter {

    /**
     * Converts temperature from Fahrenheit to Celsius
     * Formula: Celsius = (Fahrenheit - 32) * 5 / 9
     *
     * @param fahrenheit temperature in Fahrenheit
     * @return temperature in Celsius
     */
    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    /**
     * Converts temperature from Celsius to Fahrenheit
     * Formula: Fahrenheit = (Celsius * 9 / 5) + 32
     *
     * @param celsius temperature in Celsius
     * @return temperature in Fahrenheit
     */
    public double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    /**
     * Converts temperature from Kelvin to Celsius
     * Formula: Celsius = Kelvin - 273.15
     *
     * @param kelvin temperature in Kelvin
     * @return temperature in Celsius
     */
    public double kelvinToCelsius(double kelvin) {
        return kelvin - 273.15;
    }

    /**
     * Checks if the given Celsius temperature is extreme
     * Extreme temperatures are below -40°C or above 50°C
     *
     * @param celsius temperature in Celsius
     * @return true if temperature is extreme, false otherwise
     */
    public boolean isExtremeTemperature(double celsius) {
        return celsius < -40 || celsius > 50;
    }

    /**
     * Main method to demonstrate temperature conversions
     */
    public static void main(String[] args) {
        TemperatureConverter converter = new TemperatureConverter();

        System.out.println("=== Temperature Converter Demo ===");
        System.out.println();

        // Test Fahrenheit to Celsius
        double fahrenheit = 100.0;
        double celsius = converter.fahrenheitToCelsius(fahrenheit);
        System.out.println("Fahrenheit to Celsius:");
        System.out.println(fahrenheit + "°F = " + String.format("%.2f", celsius) + "°C");
        System.out.println();

        // Test Celsius to Fahrenheit
        double celsius2 = 25.0;
        double fahrenheit2 = converter.celsiusToFahrenheit(celsius2);
        System.out.println("Celsius to Fahrenheit:");
        System.out.println(celsius2 + "°C = " + String.format("%.2f", fahrenheit2) + "°F");
        System.out.println();

        // Test Kelvin to Celsius
        double kelvin = 300.0;
        double celsiusFromKelvin = converter.kelvinToCelsius(kelvin);
        System.out.println("Kelvin to Celsius:");
        System.out.println(kelvin + "K = " + String.format("%.2f", celsiusFromKelvin) + "°C");
        System.out.println();

        // Test extreme temperature
        double tempToCheck = 60.0;
        boolean isExtreme = converter.isExtremeTemperature(tempToCheck);
        System.out.println("Temperature Check:");
        System.out.println(tempToCheck + "°C is " + (isExtreme ? "EXTREME" : "NORMAL"));
        System.out.println();

        System.out.println("=== Conversion Complete ===");
    }
}
