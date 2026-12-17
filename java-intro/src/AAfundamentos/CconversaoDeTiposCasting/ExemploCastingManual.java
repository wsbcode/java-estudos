package AAfundamentos.CconversaoDeTiposCasting;

public class ExemploCastingManual {

    public static void main(String[] args) {

        // CONVERSÃO EXPLÍCITA: double → int pode perder a parte decimal
        // Precisa do (int) na frente para o Java aceitar
        double valorDouble = 9.75;
        int valorInteiro = (int) valorDouble;
        System.out.println("Int: " + valorInteiro);        // 9 (parte decimal DESCARTADA)

        // CONVERSÃO EXPLÍCITA: long → int pode perder informação
        // Se o valor não couber em int, o Java "quebra" o valor
        long numeroGrande = 3000000000L;
        int numeroInteiro = (int) numeroGrande;
        System.out.println("Int: " + numeroInteiro);       // valor truncado (perda de dados)

        // CONVERSÃO EXPLÍCITA: double → float perde precisão
        double valorPreciso = 3.141592653589793;
        float valorArredondado = (float) valorPreciso;
        System.out.println("Float: " + valorArredondado);  // 3.1415927 (menos casas)
    }
}