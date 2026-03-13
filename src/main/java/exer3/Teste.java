package exer3;

public class Teste {
    static void main() {
        Concatenador c = new Concatenador();
        String s1 = "Ola";
        String s2 = "xirus";
        String s3 = "legais";
        System.out.println(c.concatenar(s1, s2));
        System.out.println(c.concatenar(s1, s2, s3));
    }
}
