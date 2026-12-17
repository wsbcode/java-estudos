package AAfundamentos.BoperadoresAritimeticos;

public class ExemploAritmeticos {

    public static void main(String[] args) {

        int primeiroNumero = 10;
        int segundoNumero = 3;

        // SOMA: junta dois valores
        int soma = primeiroNumero + segundoNumero;
        System.out.println("Soma: " + soma);              // 13

        // SUBTRAÇÃO: diminui um valor do outro
        int subtracao = primeiroNumero - segundoNumero;
        System.out.println("Subtração: " + subtracao);    // 7

        // MULTIPLICAÇÃO: multiplica dois valores
        int multiplicacao = primeiroNumero * segundoNumero;
        System.out.println("Multiplicação: " + multiplicacao); // 30

        // DIVISÃO: divide (int / int = int, descarta o resto)
        int divisaoInteira = primeiroNumero / segundoNumero;
        System.out.println("Divisão inteira: " + divisaoInteira); // 3

        // RESTO: sobra da divisão inteira
        int resto = primeiroNumero % segundoNumero;
        System.out.println("Resto: " + resto);            // 1
    }
}