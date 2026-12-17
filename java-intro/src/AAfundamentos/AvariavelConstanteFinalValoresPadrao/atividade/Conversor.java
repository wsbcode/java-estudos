package AAfundamentos.AvariavelConstanteFinalValoresPadrao.atividade;

public class Conversor {

    // CONSTANTE: valor imutável — taxa de câmbio fixa
    // Uma vez definida, não pode ser alterada em nenhum ponto do código
    static final double TAXA_DOLAR = 5.20;

    // VARIÁVEL: valor padrão 0.0 — será atribuído depois
    double valorEmReais;

    public static void main(String[] args) {

        Conversor conversor = new Conversor();

        // VALOR PADRÃO: atributo sem inicialização recebe 0.0 automaticamente
        System.out.println("Valor padrão: " + conversor.valorEmReais);

        // ATRIBUIÇÃO: variável recebe o valor em reais
        conversor.valorEmReais = 100.0;

        // VARIÁVEL: guarda o resultado da conversão em dólar
        // Conversão correta: reais → dólar é DIVISÃO pela taxa
        double valorEmDolar = conversor.valorEmReais / TAXA_DOLAR;

        System.out.println("Em reais: " + conversor.valorEmReais);
        System.out.println("Em dólar: " + valorEmDolar);
    }
}