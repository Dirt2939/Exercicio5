package exer6;

public class Comparador {
    public int retornarMaiorNumero(int n1, int n2) {
        if (n1 > n2) {
            return n1;
        }
        return n2;
    }

    public int retornarMaiorNumero(int n1, int n2, int n3) {
        if (n1 > n2 && n1 > n3) {
            return n1;
        } else if (n2 > n1 && n2 > n3) {
            return n2;
        }

        return n3;
    }

    public double retornarMaiorNumero(double n1, double n2) {
        if (n1 > n2) {
            return n1;
        }
        return n2;
    }
}
