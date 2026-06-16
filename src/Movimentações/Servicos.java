package Movimentações;
import Credencial.Usuario;
import java.util.Scanner;

public class Servicos {
    Scanner imput = new Scanner(System.in);


    public void consultarSaldo(Usuario usuario) {
        System.out.println("Saldo: R$ " + usuario.getSaldo());
    }

    public void deposito(Usuario usuario) {

        System.out.println("Digite o valor que deseja depositar: ");
        double valor = imput.nextDouble();

        if (valor <= 0) {
            System.out.println("Valor inválido!");

        } else {
            usuario.setSaldo(
                    usuario.getSaldo() + valor
            );
            System.out.println("\nDepósito realizado! Saldo atual: " + usuario.getSaldo());
        }
    }

    public void sacar(Usuario usuario) {

        System.out.println("Digite o valor que deseja sacar: ");
        double valorSaque = imput.nextDouble();

        if (valorSaque <= usuario.getSaldo()) {
            usuario.setSaldo(
                    usuario.getSaldo() - valorSaque
            );
            System.out.println("\nSaque realizado com sucesso! Saldo atual: " + usuario.getSaldo());
        } else {
            System.out.println("Valor não disponível para saque.");
        }
    }

}
