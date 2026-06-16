package Movimentações;
import Credencial.Usuario;

import java.util.Scanner;

public class Reserva {
    Scanner imput = new Scanner(System.in);

    public void consultarInvestimento(Usuario usuario) {

        double valorInvestido =
                usuario.getRendimento();

        double lucro =
                valorInvestido * 0.02;

        double total =
                valorInvestido + lucro;

        System.out.println("Valor investido: R$ "
                + valorInvestido);

        System.out.println("Rendimento (2%): R$ "
                + lucro);

        System.out.println("Total disponível: R$ "
                + total);
    }

    // Investir

    public void investir (Usuario usuario) {

        //System.out.println("Valor que deseja investir: ");
        //double valor = imput.nextDouble();

        //if (valor <= 0) {
            //System.out.println("Valor inválido");
            //return;

        //} else if (valor < usuario.getSaldo()) {
           // System.out.println("Saldo insuficente");
            //return;
        }
        //usuario.setSaldo(
                //usuario.getSaldo() - valor
        //);

       // usuario.setRendimento(
              //  usuario.getRendimento() + valor
        //);

        //System.out.println("Investimento realizado com sucesso!");
    //}


    //Depositar no investimento

    public void depositar (Usuario usuario) {

        System.out.println("Valor que deseja aplicar: ");
        double valor = imput.nextDouble();

        if (valor <= 0) {
            System.out.println("Valor inválido");
            return;
        }
        usuario.setSaldo(
                usuario.getRendimento() + valor
        );
        System.out.println("Valor aplicado com sucesso!");
    }

    //Resgatar valor do investimento

    public void resgatar(Usuario usuario) {

        System.out.println("Valor que deseja resgatar:");
        double valor = imput.nextDouble();

        if (valor > usuario.getRendimento()) {
            System.out.println("Valor indisponível.");
            return;
        }

        double valorComRendimento = valor * 1.02;

        usuario.setRendimento(
                usuario.getRendimento() - valor
        );

        usuario.setSaldo(
                usuario.getSaldo() + valorComRendimento
        );

        System.out.println("Resgate realizado!");
    }

}
