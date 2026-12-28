package src;

import java.math.BigDecimal;

public class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular) {
        this.titular = titular;
    }

    double getSaldo() {
        return saldo;   // "toma aqui o valor do saldo"
    }

    boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor deve ser maior que zero");
            return false;
        } else {
            saldo = saldo + valor;
            return true;
        }
    }

    boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O valor deve ser maior que zero");
            return false;

        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente");
            return false;

        } else {
            saldo = saldo - valor;
            return true;
        }
    }
}