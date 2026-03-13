package exer7;

public class Conta {
    private int id;
    private double saldoInicial;
    private String tipoConta;

    public Conta() {
    }

    public Conta(int id) {
        this.id = id;
    }

    public Conta(int id, double saldoInicial) {
        this.id = id;
        this.saldoInicial = saldoInicial;
    }

    public Conta(int id, double saldoInicial, String tipoConta) {
        this.id = id;
        this.saldoInicial = saldoInicial;
        this.tipoConta = tipoConta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(double saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    @Override
    public String toString() {
        return "Conta{" +
                "id=" + id +
                ", saldoInicial=" + saldoInicial +
                ", tipoConta='" + tipoConta + '\'' +
                '}';
    }
}
