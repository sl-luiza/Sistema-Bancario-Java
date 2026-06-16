package Credencial;
import java.util.Scanner;
import Dados.BancoDeDados;

public class Login {

    Scanner imput = new Scanner(System.in);

    public Usuario entrar() {

        while (true) {
            String cpf;
            String senha;

            System.out.println("=== ENTRAR ===");

            System.out.println("CPF: ");
            cpf = imput.nextLine();

            System.out.println("Senha: ");
            senha = imput.nextLine();

            for (Usuario usuario : BancoDeDados.usuarios) {
                if (usuario.getCpf().equals(cpf)
                        && usuario.getSenha().equals(senha)) {

                    System.out.println("Login realizado com sucesso!");
                    return usuario;
                }
            }
            System.out.println("CPF ou senha incorretos.Tente novamente");

        }
    }
}