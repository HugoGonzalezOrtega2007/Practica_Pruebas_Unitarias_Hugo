package TresEnRaya;

import java.util.Random;
import java.util.Scanner;

public class TresEnRaya {

    public static boolean validarYColocarFicha(char[][] tablero, int fila, int columna, char simbolo) {
        if (fila < 0 || fila >= 3 || columna < 0 || columna >= 3 || tablero[fila][columna] != ' ') {
            return false;
        }
        tablero[fila][columna] = simbolo;
        return true;
    }

    public static boolean comprobarGanador(char[][] tablero, char simbolo) {
        for (int i = 0; i < 3; i++) {
            if ((tablero[i][0] == simbolo && tablero[i][1] == simbolo && tablero[i][2] == simbolo) ||
                    (tablero[0][i] == simbolo && tablero[1][i] == simbolo && tablero[2][i] == simbolo)) {
                return true;
            }
        }
        return (tablero[0][0] == simbolo && tablero[1][1] == simbolo && tablero[2][2] == simbolo) ||
                (tablero[0][2] == simbolo && tablero[1][1] == simbolo && tablero[2][0] == simbolo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String[] rivales = {"Alex", "Marta", "Sergio", "Diego", "Rosa"};
        String rival = rivales[rand.nextInt(rivales.length)];
        int vicJ = 0, vicR = 0;

        while (true) {
            char[][] tablero = {{' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}};
            boolean turnoJ = rand.nextBoolean();
            int jugadas = 0;

            while (jugadas < 9) {
                for (int i = 0; i < 3; i++) {
                    System.out.println(" " + tablero[i][0] + " | " + tablero[i][1] + " | " + tablero[i][2]);
                    if (i < 2) System.out.println("-----------");
                }

                String actual = rival;
                char simbolo = 'O';
                if (turnoJ) {
                    actual = "Jugador";
                    simbolo = 'X';
                }

                System.out.println("Turno de " + actual + " (" + simbolo + ")");
                int f = sc.nextInt();
                int c = sc.nextInt();

                if (validarYColocarFicha(tablero, f, c, simbolo)) {
                    jugadas++;
                    if (comprobarGanador(tablero, simbolo)) {
                        if (turnoJ) vicJ++; else vicR++;
                        System.out.println("Ganó " + actual);
                        break;
                    }
                    turnoJ = !turnoJ;
                } else {
                    System.out.println("Movimiento inválido");
                }

                if (jugadas == 9) System.out.println("Empate");
            }
            System.out.println("Marcador: Jugador " + vicJ + " - " + rival + " " + vicR);
        }
    }
}