package src;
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