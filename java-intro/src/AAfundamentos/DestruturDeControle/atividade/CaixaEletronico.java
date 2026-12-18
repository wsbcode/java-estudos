package AAfundamentos.DestruturDeControle.atividade;

public class CaixaEletronico {

    public static void main(String[] args) {

        // IF/ELSE: valida senha
        String senhaDigitada = "1234";
        String senhaCorreta = "1234";

        if (senhaDigitada.equals(senhaCorreta)) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Senha incorreta");
            return;   // encerra o programa
        }

        // SWITCH: escolhe a operação
        int opcaoMenu = 2;
        switch (opcaoMenu) {
            case 1:
                System.out.println("Saque");
                break;
            case 2:
                System.out.println("Depósito");
                break;
            case 3:
                System.out.println("Saldo");
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        // FOR: repete 3 vezes (simula 3 saques)
        for (int contador = 1; contador <= 3; contador++) {
            System.out.println("Saque número: " + contador);
        }

        // FOR-EACH: percorre histórico de transações
        String[] historicoTransacoes = {"Saque 50", "Depósito 100", "Saque 20"};
        for (String transacaoAtual : historicoTransacoes) {
            System.out.println("Transação: " + transacaoAtual);
        }

        // WHILE: repete enquanto houver tentativas
        int tentativasRestantes = 2;
        while (tentativasRestantes > 0) {
            System.out.println("Tentativa restante: " + tentativasRestantes);
            tentativasRestantes--;
        }
    }
}