package AAOrientacaoObjetos.LdiferencaEqualEigualIgual.atividade;


public class SistemaLogin {

    public static void main(String[] args) {

        String senhaCadastrada = new String("1234");
        String senhaDigitada = new String("1234");

        //  ERRADO: == compara referência, dá false mesmo com texto igual
        if (senhaDigitada == senhaCadastrada) {
            System.out.println("Login com == (errado)");
        }

        //  CORRETO: equals compara o conteúdo do texto
        if (senhaDigitada.equals(senhaCadastrada)) {
            System.out.println("Login liberado");
        } else {
            System.out.println("Senha incorreta");
        }
    }
}
