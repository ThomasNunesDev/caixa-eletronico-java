import java.util.Scanner;

/**
 * Simulador de Caixa Eletronico em Console
 */

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int SENHA_CORRETA = 1234;
        final int LIMITE_SAQUE = 1000;

        double saldo = 0;
        String extrato = "";
        int opcao;

        // ===== LOGIN: 3 tentativas =====
        boolean acessoLiberado = false;

        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Digite a senha (tentativa " + tentativa + " de 3): ");
            int senha = scanner.nextInt();

            if (senha == SENHA_CORRETA) {
                acessoLiberado = true;
                break;
            }
            System.out.println("Senha incorreta!");
        }

        if (!acessoLiberado) {
            System.out.println("Cartão bloqueado.");
            scanner.close();
            return; // encerra o programa
        }

        // ===== MENU =====
        do {
            System.out.println("\n===== CAIXA ELETRÔNICO =====");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Ver extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("Saldo: R$ %.2f%n", saldo);
                    break;

                case 2:
                    System.out.print("Valor do depósito: R$ ");
                    double deposito = scanner.nextDouble();

                    if (deposito <= 0) {
                        System.out.println("Valor inválido! Digite um valor maior que zero.");
                    } else {
                        saldo += deposito;
                        extrato += String.format("Depósito: + R$ %.2f%n", deposito);
                        System.out.println("Depósito realizado com sucesso!");
                    }
                    break;

                case 3:
                    System.out.print("Valor do saque (apenas valores inteiros): R$ ");
                    int saque = scanner.nextInt();

                    if (saque <= 0) {
                        System.out.println("Valor inválido! Digite um valor maior que zero.");
                    } else if (saque > LIMITE_SAQUE) {
                        System.out.println("Limite por saque: R$ " + LIMITE_SAQUE);
                    } else if (saque > saldo) {
                        System.out.println("Saldo insuficiente!");
                    } else if (saque == 1 || saque == 3) {
                        System.out.println("Não é possível sacar esse valor com as cédulas disponíveis.");
                    } else {
                        saldo -= saque;
                        extrato += String.format("Saque: - R$ %.2f%n", (double) saque);

                        // Cálculo das cédulas
                        int resto = saque;
                        int notas100 = resto / 100;
                        resto = resto % 100;
                        int notas50 = resto / 50;
                        resto = resto % 50;
                        int notas20 = resto / 20;
                        resto = resto % 20;
                        int notas10 = resto / 10;
                        resto = resto % 10;
                        int notas5 = resto / 5;
                        resto = resto % 5;
                        int notas2 = resto / 2;

                        System.out.println("Saque realizado! Cédulas entregues:");
                        if (notas100 > 0) System.out.println(notas100 + " x R$ 100");
                        if (notas50 > 0)  System.out.println(notas50 + " x R$ 50");
                        if (notas20 > 0)  System.out.println(notas20 + " x R$ 20");
                        if (notas10 > 0)  System.out.println(notas10 + " x R$ 10");
                        if (notas5 > 0)   System.out.println(notas5 + " x R$ 5");
                        if (notas2 > 0)   System.out.println(notas2 + " x R$ 2");
                    }
                    break;

                case 4:
                    System.out.println("\n----- EXTRATO -----");
                    if (extrato.isEmpty()) {
                        System.out.println("Nenhuma movimentação.");
                    } else {
                        System.out.print(extrato);
                    }
                    System.out.printf("Saldo atual: R$ %.2f%n", saldo);
                    break;

                case 0:
                    System.out.println("Obrigado por usar o caixa. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}