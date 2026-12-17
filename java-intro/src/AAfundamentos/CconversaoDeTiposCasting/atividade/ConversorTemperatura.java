package AAfundamentos.CconversaoDeTiposCasting.atividade;

public class ConversorTemperatura {

    public static void main(String[] args) {

        // VARIÁVEL ORIGINAL: temperatura em double
        double temperaturaCelsius = 36.7;

        // CASTING: double → int descarta a parte decimal
        int temperaturaTruncada = (int) temperaturaCelsius;
        System.out.println("Truncada: " + temperaturaTruncada); // 36

        // VARIÁVEL ORIGINAL: temperatura inteira
        int temperaturaInteira = 37;

        // CONVERSÃO IMPLÍCITA: int → double é automático
        double temperaturaDouble = temperaturaInteira;
        System.out.println("Double: " + temperaturaDouble); // 37.0

        // DIVISÃO SEM CAST: int / int = int (descarta o resto)
        int primeiro = 9;
        int segundo = 4;
        double divisaoSemCast = primeiro / segundo;
        System.out.println("Sem cast: " + divisaoSemCast); // 2.0

        // DIVISÃO COM CAST: (double) força a divisão com casas decimais
        double divisaoComCast = (double) primeiro / segundo;
        System.out.println("Com cast: " + divisaoComCast); // 2.25
    }
}