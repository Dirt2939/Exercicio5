package exer5;

public class Teste {
    static void main() {
        Impressora i = new Impressora();
        String texto = "Xiru";
        i.imprimir(texto);
        i.imprimir(texto, i.isCaixaAlta(texto));
        i.imprimir(texto, i.isCaixaAlta(texto), i.qntdCarc(texto));
    }
}
