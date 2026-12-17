package AAfundamentos.AvariavelConstanteFinalValoresPadrao.atividade;

public class Loja {

    // CONSTANTE: valor imutável — representa uma regra de negócio
    // Uma vez definido, não pode ser alterado em nenhum ponto do código
    static final double TAXA_JUROS = 0.10;

    public static void main(String[] args) {

        // VARIÁVEL: valor mutável — muda conforme a venda
        double precoProduto = 100.0;
        double totalVendas = precoProduto + (precoProduto * TAXA_JUROS);

        // ALTERAÇÃO: aqui o valor da variável foi mudado normalmente
        precoProduto = 200.0;
        totalVendas = precoProduto + (precoProduto * TAXA_JUROS);
        System.out.println("Total de vendas: " + totalVendas); // 220.0
    }
}
