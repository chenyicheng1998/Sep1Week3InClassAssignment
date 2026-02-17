import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private TemperatureConverter converter;

    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

    @Test
    void fahrenheitToCelsius() {
        // Test freezing point of water
        assertEquals(0, converter.fahrenheitToCelsius(32), 0.01);

        // Test boiling point of water
        assertEquals(100, converter.fahrenheitToCelsius(212), 0.01);

        // Test negative temperature
        assertEquals(-40, converter.fahrenheitToCelsius(-40), 0.01);

        // Test room temperature
        assertEquals(20, converter.fahrenheitToCelsius(68), 0.01);

        // Test zero Fahrenheit
        assertEquals(-17.78, converter.fahrenheitToCelsius(0), 0.01);
    }

    @Test
    void celsiusToFahrenheit() {
        // Test freezing point of water
        assertEquals(32, converter.celsiusToFahrenheit(0), 0.01);

        // Test boiling point of water
        assertEquals(212, converter.celsiusToFahrenheit(100), 0.01);

        // Test negative temperature
        assertEquals(-40, converter.celsiusToFahrenheit(-40), 0.01);

        // Test room temperature
        assertEquals(68, converter.celsiusToFahrenheit(20), 0.01);

        // Test negative celsius
        assertEquals(14, converter.celsiusToFahrenheit(-10), 0.01);
    }

    @Test
    void isExtremeTemperature() {
        // Test extreme cold temperatures (below -40°C)
        assertTrue(converter.isExtremeTemperature(-41));
        assertTrue(converter.isExtremeTemperature(-50));
        assertTrue(converter.isExtremeTemperature(-100));

        // Test extreme hot temperatures (above 50°C)
        assertTrue(converter.isExtremeTemperature(51));
        assertTrue(converter.isExtremeTemperature(60));
        assertTrue(converter.isExtremeTemperature(100));

        // Test boundary values
        assertFalse(converter.isExtremeTemperature(-40));
        assertFalse(converter.isExtremeTemperature(50));

        // Test normal temperatures
        assertFalse(converter.isExtremeTemperature(0));
        assertFalse(converter.isExtremeTemperature(20));
        assertFalse(converter.isExtremeTemperature(25));
        assertFalse(converter.isExtremeTemperature(-20));
    }

    @Test
    void kelvinToCelsius() {
        // Test the example from the assignment: 300 K = 26.85°C
        assertEquals(26.85, converter.kelvinToCelsius(300), 0.01);

        // Test absolute zero (0 K = -273.15°C)
        assertEquals(-273.15, converter.kelvinToCelsius(0), 0.01);

        // Test freezing point of water (273.15 K = 0°C)
        assertEquals(0, converter.kelvinToCelsius(273.15), 0.01);

        // Test boiling point of water (373.15 K = 100°C)
        assertEquals(100, converter.kelvinToCelsius(373.15), 0.01);

        // Test room temperature (293.15 K = 20°C)
        assertEquals(20, converter.kelvinToCelsius(293.15), 0.01);
    }
}