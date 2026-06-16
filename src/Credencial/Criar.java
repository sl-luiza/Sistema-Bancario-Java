package Credencial;
import Dados.BancoDeDados;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Criar {

    public void cadastrar() {

        Scanner imput = new Scanner(System.in);

        String nome;
        String cpf;
        String dataNascimento;
        String senha;
        String rendimento;

        System.out.println("==== CRIAR CONTA ====");

        // Nome
        while (true) {

            System.out.println("Nome completo: ");
            nome = imput.nextLine();

            if (nome.contains(" ")) {
                break;
            } else {
                System.out.println("Digite nome e sobrenome.");
            }
        }

        // CPF
        while (true) {

            System.out.println("CPF: ");
            cpf = imput.nextLine();

            if (cpf.length() == 11) {
                break;
            } else {
                System.out.println("O CPF deve conter 11 dígitos");
            }
        }

        // Data
        while (true) {

            System.out.println("Digite sua data de nascimento (dd/MM/yyyy): ");
            dataNascimento = imput.nextLine();

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            try {
                LocalDate.parse(dataNascimento, formato);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido. Use dd/MM/yyyy.");
            }
        }


        // Senha
        while (true) {

            System.out.println("Digite sua senha (deve conter 6 dígitos): ");
            senha = imput.nextLine();

            if (senha.length() == 6) {
                break;
            } else {
                System.out.println("A senha deve conter 6 dígitos");
            }
        }


        Usuario novoUsuario = new Usuario(
                nome,
                cpf,
                dataNascimento,
                senha
        );

        BancoDeDados.usuarios.add(novoUsuario);

        System.out.println("Conta criada com sucesso!");
    }
}