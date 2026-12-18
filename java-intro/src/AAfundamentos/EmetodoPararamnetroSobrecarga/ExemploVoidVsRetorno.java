package AAfundamentos.EmetodoPararamnetroSobrecarga;

public class ExemploVoidVsRetorno {

    // VOID: não devolve nada — só executa uma ação
    static void exibirMensagem(String mensagem) {
        System.out.println("Mensagem: " + mensagem);
    }

    // RETORNO: devolve um valor — pode ser usado em expressões
    static String montarMensagem(String nome) {
        return "Olá, " + nome;
    }

    public static void main(String[] args) {

        // VOID: chama e não guarda nada
        exibirMensagem("Bem-vindo");

        // RETORNO: chama e guarda o valor
        String mensagemCompleta = montarMensagem("Ana");
        System.out.println(mensagemCompleta); // Olá, Ana
    }
}
