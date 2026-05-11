package Calculadora;

public class Calculadora {
    private int resultado;

    public Calculadora() {
        this.resultado = resultado;
    }

    public int getResultado() {
        return resultado;
    }
    public void setResultado(int resultado) {
        this.resultado = resultado;
    }

    public int suma (int a, int b) {
        return a+b;
    }

    public int resta (int a, int b) {
        return a-b;
    }

    public int division (int a, int b) {
        if (a==0 || b==0) {
            System.out.println("0");
        } else {
            return a/b;
        }
        return 0;
    }

    public int multiplicacion (int a, int b) {
        return a*b;
    }
}
