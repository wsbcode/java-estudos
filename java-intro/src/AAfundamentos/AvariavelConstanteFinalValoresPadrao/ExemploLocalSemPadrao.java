package AAfundamentos.AvariavelConstanteFinalValoresPadrao;

public class ExemploLocalSemPadrao {
    public static void main(String[] args) {

        // VARIÁVEL LOCAL: NÃO ganha valor padrão — precisa ser inicializada
        // int quantidadeProduto;        // ❌ não inicializada
        // System.out.println(quantidadeProduto); // ❌ erro de compilação

        // INICIALIZAÇÃO MANUAL: o valor foi atribuído antes de usar
        int quantidadeProdutos = 10;
        System.out.println("Quantidade de produtos: " + quantidadeProdutos);
    }
}
