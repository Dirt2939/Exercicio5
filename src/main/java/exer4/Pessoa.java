package exer4;

public class Pessoa {
    public void exibirDados(String nome) {
        System.out.println("Nome: "+nome);
    }

    public void exibirDados(String nome, int idade) {
        System.out.printf("Nome: %s \nIdade: %d\n", nome, idade);
    }

    public void exibirDados(String nome, int idade, String cidade) {
        System.out.printf("Nome: %s \nIdade: %d\nCidade: %s\n", nome, idade, cidade);
    }

}
