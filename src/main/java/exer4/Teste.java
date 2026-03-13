package exer4;

public class Teste {
    static void main() {
        Pessoa p = new Pessoa();
        String nome = "Xiru";
        int idade = 30;
        String cidade = "Xirulandia";
        p.exibirDados(nome);
        p.exibirDados(nome, idade);
        p.exibirDados(nome, idade, cidade);
    }
}
