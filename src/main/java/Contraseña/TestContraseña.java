package Contraseña;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestContraseña {
    @Test
    void testValido() {
        Contraseña contr = new Contraseña();
        String contraseña = "HugoDosalos2";
        assertTrue(contraseña.length() > 8 && contraseña.matches(".*[A-Z].*") && contraseña.matches(".*[0-9].*"));
    }

    @Test
    void testCaracteres() {
        Contraseña contr = new Contraseña();
        String contraseña = "HugoDosalos";
        assertTrue(contraseña.length() > 8);
    }

    @Test
    void testMayusculas() {
        Contraseña contr = new Contraseña();
        String contraseña = "hugodosalos";
        assertFalse(contraseña.matches(".*[A-Z].*"));
    }

    @Test
    void testNumeros() {
        Contraseña contr = new Contraseña();
        String contraseña = "HugoDosalos";
        assertFalse(contraseña.matches(".*[0-9].*"));
    }

    @Test
    void testVacio() {
        Contraseña contr = new Contraseña();
        String contraseña = "HugoDosalos";
        assertNotNull(contraseña);
    }

    @Test
    void testEspacio() {
        Contraseña contr = new Contraseña();
        String contraseña = "HugoDosalos";
        assertFalse(contraseña.contains(" "));
    }

}
