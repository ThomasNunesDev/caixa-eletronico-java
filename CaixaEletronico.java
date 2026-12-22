import java.util.Scanner;
/**
 * Simulador de Caixa Eletronico em Console
 */

public class CaixaEletronico {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        final int SENHA_CORRETA = 4321;
        final int LIMITE_SAQUE = 1000;

        int saldo = 0;
        String extrato = "";
        int opcao;
        boolean acessoLiberado = false;

        System.out.println("Você tem 3 tentativas, na terceira será bloqueado!");
        for(int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.println("Digite a senha: ");
            System.out.println("(tentativa" + tentativa + " de 3)");
            int senha = sc.nextInt();

            if(senha == SENHA_CORRETA){
                System.out.println("Acesso liberado!");
                acessoLiberado = true;
                break;
            }
            
            if(tentativa < 3){
                System.out.println("Senha incorreta, tente novamente!");
            }
        }

        if(!acessoLiberado){
                System.out.println("Cartão bloqueado!");
                sc.close();
                return ;
            }

            do {
                System.out.println("\n--  Caixa Eletrônico  --");
                System.out.println("1 - Ver Saldo");
                System.out.println("2 - Depositar");
                System.out.println("3 - Sacar");
                System.out.println("4 - Extrato");
                System.out.println("0 - Sair");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.printf("Saldo: R$ %d%n", saldo);
                        break;
                    
                    case 2:
                        System.out.println("Valor do depósito: ");
                        int deposito = sc.nextInt();

                        if(deposito <= 0 || deposito == 1 || deposito == 3){
                            System.out.println("Valor inválido!");
                        } else {
                            saldo += deposito;
                            extrato += String.format("Depósito: + R$ %.2f%n", (double) deposito);
                            System.out.println("Depósito realizado com sucesso!");
                        }
                        break;

                    case 3:
                        System.out.println("Qual o valor do saque(apenas valores inteiros)?");
                        System.out.println("Notas disponíveis: 100, 50, 20, 10, 5 e 2");
                        int saque = sc.nextInt();

                        if(saque <= 0 ) {
                            System.out.println("Valor inválido!");
                        } else if (saque > LIMITE_SAQUE ) {
                            System.out.println("Limite por saque: R$" + LIMITE_SAQUE);
                        } else if(saque > saldo){
                            System.out.println("Saldo insuficiente!");
                        }  else if (saque == 1 || saque == 3) {
                            System.out.println("Não é possível sacar esse valor com as cédulas disponíveis."); 
                        } else {
                            saldo -= saque;
                            extrato += String.format("Saque: - R$ %.2f%n", (double) saque);
                            System.out.println("Saque realizado com sucesso!");
                            
                            int resto = saque;
                            int notas5 = 0;
                            if (resto % 2 != 0) { // valor ímpar usa uma nota de 5
                                notas5 = 1;
                                resto -= 5;
                            }
                            int notas100 = resto / 100;
                            resto = resto % 100;
                            int notas50 = resto / 50;
                            resto = resto % 50;
                            int notas20 = resto / 20;
                            resto = resto % 20;
                            int notas10 = resto / 10;
                            resto = resto % 10;
                            int notas2 = resto / 2;
                            
                            if(notas100 > 0) System.out.println(notas100 + "x R$100");
                            if(notas50 > 0) System.out.println(notas50 + "x R$50");
                            if(notas20 > 0) System.out.println(notas20 + "x R$20");
                            if(notas10 > 0) System.out.println(notas10 + "x R$10");
                            if(notas5 > 0) System.out.println(notas5 + "x R$5");
                            if(notas2 > 0) System.out.println(notas2 + "x R$2");
                        }
                        break;

                    case 4:
                        System.out.println("--  Extrato  --");
                        if(extrato.isEmpty()){
                            System.out.println("Nenhuma movimentação");
                        } else {
                            System.out.println(extrato);
                            System.out.printf("Saldo atual: R$ %d%n", saldo);
                        }
                        break;

                    case 0:
                        System.out.println("Obrigado por usar o caixa. Até logo!");
                        break;    
                        
                    default:
                        System.out.println("Opção inválida");
                        break;
                }

                if (opcao != 0){
                    System.out.println("\nPressione Enter para voltar ao menu");
                    sc.nextLine();
                    sc.nextLine();
                }
                
            } while(opcao != 0);

            sc.close();
    
    }

    
}
