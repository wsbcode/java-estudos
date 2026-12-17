package AAfundamentos.AvariavelConstanteFinalValoresPadrao;

public class ExemploVariavelConstante {
    public static void main(String[] args) {

        // VARIÁVEL: guarda um valor que PODE ser alterado durante o programa
        int idadeCliente = 34;
        idadeCliente = 45; // aqui o valor foi alterado normalmente
        System.out.println("idadeCliente = " + idadeCliente);

        // CONSTANTE: recebe um valor que NÃO PODE ser alterado depois
        // Aqui o valor é imutável — uma vez atribuído, nunca mais muda
        final double TAXA_DE_JUROS = 0.05;
        // TAXA_JUROS = 0.10;  // ❌ erro: valor imutável, não pode ser reatribuído
        System.out.println("TAXA_DE_JUROS = " + TAXA_DE_JUROS);

    }
}
