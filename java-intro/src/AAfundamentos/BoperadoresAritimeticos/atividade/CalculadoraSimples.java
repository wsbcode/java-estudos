package AAfundamentos.BoperadoresAritimeticos.atividade;

public class CalculadoraSimples {
    public static void main(String[] args) {

        int primeiroNumero = 7;
        int segundoNumero = 2;

        // SOMA: junta dois valores
        int soma = primeiroNumero + segundoNumero;
        System.out.println("Soma: " + soma);

        // SUBTRAÇÃO: diminui um valor do outro
        int subtracao = primeiroNumero - segundoNumero;
        System.out.println("Subtração: " + subtracao);

        // MULTIPLICAÇÃO: multiplica dois valores
        int multiplicacao = primeiroNumero * segundoNumero;
        System.out.println("Multiplicação: " + multiplicacao);

        // DIVISÃO INTEIRA: descarta o resto
        int divisao = primeiroNumero / segundoNumero;
        System.out.println("Divisão inteira: " + divisao);

        // RESTO: sobra da divisão inteira
        int resto = primeiroNumero % segundoNumero;
        System.out.println("Resto: " + resto);

        // RELACIONAL: verifica se o primeiro é maior que o segundo
        boolean primeiroEhMaior = primeiroNumero > segundoNumero;
        System.out.println("Primeiro é maior: " + primeiroEhMaior);

        // RELACIONAL + ARITMÉTICO: resto da divisão por 2 é zero?
        boolean primeiroEhPar = (primeiroNumero % 2 == 0);
        System.out.println("Primeiro é par: " + primeiroEhPar);
    }
}