import Credencial.Criar;
import Credencial.Login;
import Credencial.Usuario;
import Movimentações.Reserva;
import Movimentações.Servicos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner imput = new Scanner(System.in);

        System.out.println("=== ADSBank ===");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Entrar");
        System.out.print("Escolha uma opção: ");

        int opcao = imput.nextInt();
        imput.nextLine(); // limpa o Enter

        Usuario usuarioLogado = null;

        if (opcao == 1) {

            Criar criar = new Criar();
            criar.cadastrar();

            System.out.println("\nAgora faça login.\n");

            Login login = new Login();
            usuarioLogado = login.entrar();

        } else if (opcao == 2) {

            Login login = new Login();
            usuarioLogado = login.entrar();

        } else {
            System.out.println("Opção inválida.");
            return;
        }

        if (usuarioLogado == null) {
            return;
        }

        System.out.println("\n=== LOGIN REALIZADO ===");
        System.out.println("\nBem-vindo(a), " + usuarioLogado.getNome());

        Servicos servicos = new Servicos();
        Reserva reserva = new Reserva();

        while (true) {
            System.out.println("\nQual serviço deseja realizar? ");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Depositar valor");
            System.out.println("3 - Sacar valor");
            System.out.println("4 - Investimentos");
            System.out.println("5 - Sair");

            int servico = imput.nextInt();

            if (servico == 1) {
                servicos.consultarSaldo(usuarioLogado);

            } else if (servico == 2) {
                servicos.deposito(usuarioLogado);

            } else if (servico == 3) {
                servicos.sacar(usuarioLogado);

            } else if (servico == 4) {
                while (true) {
                    System.out.println("\n=== INVESTIMENTOS ===");
                    System.out.println("1 - Consultar investimento");
                    System.out.println("2 - Investir");
                    System.out.println("3 - Aplicar mais dinheiro");
                    System.out.println("4 - Resgatar");
                    System.out.println("5 - Voltar");

                    int opcaoInvestimento = imput.nextInt();

                    if (opcaoInvestimento == 1) {
                        reserva.consultarInvestimento(usuarioLogado);

                    } else if (opcaoInvestimento == 2) {
                     reserva.investir(usuarioLogado);

                    } else if (opcaoInvestimento == 3) {
                        reserva.depositar(usuarioLogado);

                    } else if (opcaoInvestimento == 4) {
                        reserva.resgatar(usuarioLogado);

                    } else if (opcaoInvestimento == 5) {
                        break; // volta para o menu principal
                    } else {
                        System.out.println("Opção inválida!");
                    }
                }

            } else if (servico == 5){
                System.out.println("Encerrando");
                break;

            } else {
                System.out.println("Opção inválida!");
            }
        }
    }
}