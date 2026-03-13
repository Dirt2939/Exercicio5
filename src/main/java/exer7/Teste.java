package exer7;

public class Teste {
    static void main() {
        Conta c1 = new Conta(2);
        Conta c2 = new Conta(2, 400);
        Conta c3 = new Conta(2, 400, "corrente");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
