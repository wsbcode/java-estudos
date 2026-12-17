package AAfundamentos.CconversaoDeTiposCasting;

public class ExemploPerdaPrecisao {

    public static void main(String[] args) {

        // PERDA DE PRECISÃO: double → int descarta a parte decimal
        double precoOriginal = 19.99;
        int precoSemCentavos = (int) precoOriginal;
        System.out.println("Preço original: " + precoOriginal);   // 19.99
        System.out.println("Sem centavos: " + precoSemCentavos);  // 19

        // PERDA DE PRECISÃO: divisão de int ignora o resto
        // Aqui a perda acontece ANTES do cast, na divisão inteira
        int primeiroNumero = 7;
        int segundoNumero = 2;
        double resultadoErrado = primeiroNumero / segundoNumero;       // 3.0
        double resultadoCerto = (double) primeiroNumero / segundoNumero; // 3.5
        System.out.println("Errado: " + resultadoErrado);  // 3.0
        System.out.println("Certo: " + resultadoCerto);    // 3.5
    }
}