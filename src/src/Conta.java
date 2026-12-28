package src;

public class Conta {
    String titular;
    private int saldo;

    public Conta(String titular){
        this.titular = titular;
    }

    int getSaldo() {
        return saldo;   // "toma aqui o valor do saldo"
    }

    void depositar(int valor){
        if(valor <= 0){
            System.out.println("O valor deve ser maior que zero");
        } else {
            saldo = saldo + valor;
        }
    }

    void sacar(int valor){
        if (valor > saldo){
            System.out.println("Saldo insuficiente");
        } else if(valor < 0){
            System.out.println("O valor deve ser maior que zero");
        } else {
            saldo = saldo - valor;
        }
    }
}