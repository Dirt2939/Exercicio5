package exer2;

public class Area {
    public double calcularArea(int lado1) {
        return Math.pow(lado1, 2);
    }

    public double calcularArea(double largura, int altura) {
        return largura * altura;
    }

    public double calcularArea(double raio) {
        return Math.PI * Math.pow(raio, 2);
    }
}
