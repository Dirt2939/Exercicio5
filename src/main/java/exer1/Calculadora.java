package exer1;

public class Calculadora {
    public int subtrair(int x, int y) {
        return x - y;
    }

    public double subtrair(double x, double y) {
        if (x > y) {
            return x - y;
        }
        return y - x;
    }
}
