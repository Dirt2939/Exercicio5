package exer5;


public class Impressora {
    public void imprimir(String s) {
        System.out.println(s);
    }

    public void imprimir(String s, boolean isCaixaAlta) {
        System.out.println(s);
        System.out.println("Texto é caixa alta: "+isCaixaAlta);
    }

    public void imprimir(String s, boolean isCaixaAlta, int numCarac) {
        System.out.println(s);
        System.out.println("Texto é caixa alta: "+isCaixaAlta);
        System.out.println("Quantidade de caracteres: "+numCarac);
    }

    public boolean isCaixaAlta(String s) {
        return s.equals(s.toUpperCase());
    }

    public int qntdCarc(String s) {
        return s.length();
    }

}
