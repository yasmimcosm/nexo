import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Boneca Alice = new Boneca("Loiro");
        Alice.dancar();

        Conta conta1 = new Conta("Yasmim");
        conta1.depositar(1000);
        conta1.sacar(100);
        System.out.println("Saldo: " + conta1.getSaldo());
    }
}


class Boneca {

    String corCabelo;

    public Boneca(String corCabelo) {
        System.out.println("Boneca criada!");
        this.corCabelo = corCabelo;
    }

    public void dancar(){
        System.out.println("A boneca do cabelo " + this.corCabelo + " está dancçando");
    }
}

class Conta {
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