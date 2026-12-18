package AAfundamentos.EmetodoPararamnetroSobrecarga.atividade;

public class ConversorMoeda {

    // CONSTANTE: valor imutável — taxa de câmbio fixa
    static final double TAXA_DOLAR = 5.2;

    // MÉTODO: converte reais para dólar usando a taxa fixa
    static double converterParaDolar(double valorEmReais) {
        return valorEmReais / TAXA_DOLAR;
    }

    // SOBRECARGA: mesmo nome, mas recebe uma taxa personalizada
    static double converterParaDolar(double valorEmReais, double taxaDolar) {
        return valorEmReais / taxaDolar;   // ✅ divisão, não multiplicação
    }

    // MÉTODO VOID: só exibe a mensagem formatada
    static void exibirResultado(String moeda, double valor) {
        System.out.printf("Valor em %s: %.2f%n", moeda, valor);
    }

    public static void main(String[] args) {

        // CHAMADA 1: converte 100 reais para dólar (taxa fixa)
        System.out.println("Real para Dólar: " + converterParaDolar(100));

        // CHAMADA 2: converte 100 reais para dólar (taxa personalizada)
        System.out.println("Real para Dólar (taxa 5.98): " + converterParaDolar(100, 5.98));

        // CHAMADA 3: exibe resultado formatado
        exibirResultado("Real", 100);
    }
}