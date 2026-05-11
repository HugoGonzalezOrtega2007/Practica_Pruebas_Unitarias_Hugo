package TresEnRaya;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestTresEnRaya {
    @Test
    void colocarFichaCorrectamente() {
        char[][] tablero = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        assertTrue(TresEnRaya.validarYColocarFicha(tablero, 0, 0, 'X'));
        assertEquals('X', tablero[0][0]);
    }

    @Test
    void colocarFichaFueraDelTablero() {
        char[][] tablero = new char[3][3];
        assertFalse(TresEnRaya.validarYColocarFicha(tablero, 3, 0, 'X'));
        assertFalse(TresEnRaya.validarYColocarFicha(tablero, -1, 2, 'X'));
    }

    @Test
    void colocarFichaEnCasillaOcupada() {
        char[][] tablero = {{'X', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
        assertFalse(TresEnRaya.validarYColocarFicha(tablero, 0, 0, 'O'));
    }

    @Test
    void ganarPorFila() {
        char[][] tablero = {
                {'X', 'X', 'X'},
                {' ', 'O', ' '},
                {'O', ' ', ' '}
        };
        assertTrue(TresEnRaya.comprobarGanador(tablero, 'X'));
    }

    @Test
    void ganarPorColumna() {
        char[][] tablero = {
                {'O', 'X', ' '},
                {'O', ' ', ' '},
                {'O', 'X', ' '}
        };
        assertTrue(TresEnRaya.comprobarGanador(tablero, 'O'));
    }

    @Test
    void ganarPorDiagonalPrincipal() {
        char[][] tablero = {
                {'X', ' ', ' '},
                {'O', 'X', ' '},
                {'O', ' ', 'X'}
        };
        assertTrue(TresEnRaya.comprobarGanador(tablero, 'X'));
    }

    @Test
    void ganarPorDiagonalSecundaria() {
        char[][] tablero = {
                {' ', ' ', 'X'},
                {'O', 'X', ' '},
                {'X', ' ', 'O'}
        };
        assertTrue(TresEnRaya.comprobarGanador(tablero, 'X'));
    }

    @Test
    void partidaSinGanador() {
        char[][] tablero = {
                {'X', 'O', 'X'},
                {'X', 'O', 'O'},
                {'O', 'X', 'X'}
        };
        assertFalse(TresEnRaya.comprobarGanador(tablero, 'X'));
        assertFalse(TresEnRaya.comprobarGanador(tablero, 'O'));
    }
}