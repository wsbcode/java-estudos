package AAfundamentos.DestruturDeControle;

public class ExemploIfElse {

    public static void main(String[] args) {

        int idadeCliente = 20;

        // IF: executa só se a condição for verdadeira
        if (idadeCliente >= 18) {
            System.out.println("Maior de idade");
        }

        // IF/ELSE: escolhe entre dois caminhos
        if (idadeCliente >= 18) {
            System.out.println("Pode entrar");
        } else {
            System.out.println("Não pode entrar");
        }

        // IF/ELSE IF/ELSE: vários caminhos possíveis
        if (idadeCliente < 12) {
            System.out.println("Criança");
        } else if (idadeCliente < 18) {
            System.out.println("Adolescente");
        } else {
            System.out.println("Adulto");
        }
    }
}