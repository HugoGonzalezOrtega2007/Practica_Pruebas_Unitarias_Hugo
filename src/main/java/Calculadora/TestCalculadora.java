package Calculadora;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TestCalculadora {

    @Test
    void testSuma() {
        Calculadora calc = new Calculadora();
        assertEquals(3, calc.suma(1,2));
    }

    @Test
    void testSumaNegativa() {
        Calculadora calc = new Calculadora();
        assertEquals(-3, calc.suma(-1,-2));
    }

    @Test
    void testResta() {
        Calculadora calc = new Calculadora();
        assertEquals(3, calc.resta(5,2));
    }

    @Test
    void testMult() {
        Calculadora calc = new Calculadora();
        assertEquals(0, calc.multiplicacion(5,0));
    }

    @Test
    void testDivision() {
        Calculadora calc = new Calculadora();
        assertEquals(4, calc.division(8,2));
    }

    @Test
    void testDivisionError() {
        Calculadora calc = new Calculadora();
        assertEquals(0, calc.division(8,0));
    }

    @Test
    void testDivisionNegativa() {
        Calculadora calc = new Calculadora();
        assertEquals(-4, calc.division(8,-2));
    }

}
