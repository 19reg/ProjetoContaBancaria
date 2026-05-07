import java.util.Scanner;

public class desafio {
    public static void main (String[] args) {
        Scanner scan = new Scanner(System.in);
        String nome = "Peter Park";
        String tipoConta = "CC";
        double saldo = 1560.75;

        System.out.println("Cliente: " + nome + "\nTipo: " + tipoConta);
        int valor;


        int opcao;
        boolean continuar = true;

        do {
            System.out.println("Escolha o que deseja fazer:\n1 - Consultar saldo\n2 - Sacar\n3 - Depositar\n4 - Sair");
            opcao = scan.nextInt();
            switch (opcao) {
                case 1:
                System.out.println("Saldo: " + saldo);
                break;

                case 2:
                    System.out.println("Saldo: " + saldo);
                    System.out.println("Valor que deseja sacar: ");
                    valor = scan.nextInt();
                    if (saldo >= valor) {
                        saldo -= valor;
                        System.out.println("Saque realizado! Saldo atual: " + saldo);
                    } else {
                    System.out.println("Não é possivel realizar o saque! Valor excedido.");
                    }
                break;

                case 3:
                System.out.println("Valor que deseja depositar: ");
                valor = scan.nextInt();
                if(valor>0) {
                    saldo += valor;
                    System.out.println("Depósito realizado! Saldo atual: " + saldo);
                } else {
                    System.out.println("Não é possível realizar o depósito");
                }
                break;

                case 4:
                System.out.println("Saindo...");
                continuar = false;
                break;

                default:
                System.out.println("Opção inválida!");
        }
        }while(opcao != 4);
    }
}
