package AAfundamentos.GarrayDeclaracaoAcessoInteracao;

public class ExemploPassagemPrimitivo {
    // MÉTODO: recebe uma cópia do valor
    static void alterarNumero(int numeroRecebido) {
        numeroRecebido = 999;   // altera só a CÓPIA
        System.out.println("Dentro do método: " + numeroRecebido); // 999
    }

    public static void main(String[] args) {

        int numeroOriginal = 10;

        // CHAMADA: passa uma CÓPIA de 10 para o método
        alterarNumero(numeroOriginal);

        // FORA: o original NÃO mudou
        System.out.println("Fora do método: " + numeroOriginal); // 10
    }
}
