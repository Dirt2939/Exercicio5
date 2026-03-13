package exer8;

public class Desconto {
    private double preco;
    private double porcentagemDesconto;

    public double aplicarDesconto(double preco) {
        return preco - (10 * preco) / 100;
    }

    public double aplicarDesconto(double preco, double porcentagemDesconto) {
        return preco - (porcentagemDesconto * preco) / 100;
    }
}
