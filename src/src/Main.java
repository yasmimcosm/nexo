package src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("          PAYCORE BANK");
        System.out.println("====================================");
        System.out.println("  ");
        System.out.println("          Olá! Seja bem-vinda.");
        System.out.println("  ");

        Conta conta = null;
        while(true){
            System.out.println("[1] Criar conta");
            System.out.println("[2] Consultar saldo");
            System.out.println("[3] Depositar");
            System.out.println("[4] Sacar");
            System.out.println("[0] Sair");
            System.out.println("  ");
            System.out.println("====================================");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            switch(opcao) {
                case 1:
                    sc.nextLine();

                    System.out.print("Qual será o nome do titular?: ");
                    String name = sc.nextLine();

                    conta = new Conta(name);

                    System.out.println("Conta criada!");
                    System.out.println(" ");
                    break;

                case 2:
                    if(conta == null){
                        System.out.println(" ");
                        System.out.println("Nenhuma conta cadastrada!");
                        System.out.println(" ");
                    } else {
                        System.out.println("Saldo atual: R$ " + conta.getSaldo());
                    }
                    System.out.println(" ");
                    break;

                case 3:
                    if (conta == null) {
                        System.out.println(" ");
                        System.out.println("Nenhuma conta cadastrada!");
                        System.out.println(" ");
                        break;

                    } else {
                        System.out.print("Quanto você deseja depositar?:");
                        double moneyD = sc.nextDouble();

                        if(conta.depositar(moneyD)){
                            System.out.println(" ");
                            System.out.println("Valor depositado!");
                            System.out.println(" ");
                            break;
                        } else {
                            System.out.println(" ");
                            System.out.println("Valor solicitado é inválido, tente novamente!");
                            System.out.println(" ");
                            break;
                        }
                    }

                case 4:
                    if (conta == null) {
                        System.out.println(" ");
                        System.out.println("Nenhuma conta cadastrada!");
                        System.out.println(" ");
                        break;

                    } else {
                        System.out.print("Quanto você deseja sacar?:");
                        double moneyS = sc.nextDouble();

                        if(conta.sacar(moneyS)){
                            System.out.println(" ");
                            System.out.println("Saque realizado");
                            System.out.println(" ");
                            break;
                        } else {
                            System.out.println(" ");
                            System.out.println("Valor solicitado é inválido, tente novamente!");
                            System.out.println(" ");
                            break;
                        }
                    }

                case 0:
                    System.out.println("Saindo...");
                    System.out.println("Obrigada por utilizar o PayCore Bank!");
                    System.out.println(" ");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
                    break;
                }
            }
    }

}