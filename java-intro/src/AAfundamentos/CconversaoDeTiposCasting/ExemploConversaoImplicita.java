package AAfundamentos.CconversaoDeTiposCasting;

public class ExemploConversaoImplicita {

    public static void main(String[] args) {

        // CONVERSÃO IMPLÍCITA: int cabe em double sem perder informação
        // O Java converte sozinho, sem precisar de cast
        int quantidadeInteira = 10;
        double quantidadeDouble = quantidadeInteira;
        System.out.println("Double: " + quantidadeDouble); // 10.0

        // CONVERSÃO IMPLÍCITA: int cabe em long sem perder informação
        long quantidadeLong = quantidadeInteira;
        System.out.println("Long: " + quantidadeLong);     // 10

        // CONVERSÃO IMPLÍCITA: float cabe em double sem perder informação
        float valorFloat = 5.5f;
        double valorDouble = valorFloat;
        System.out.println("Double: " + valorDouble);      // 5.5
    }
}