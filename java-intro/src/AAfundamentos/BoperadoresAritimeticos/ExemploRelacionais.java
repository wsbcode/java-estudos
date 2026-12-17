package AAfundamentos.BoperadoresAritimeticos;

public class ExemploRelacionais {

    public static void main(String[] args) {

        int idadeMinima = 18;
        int idadeCliente = 20;

        // IGUALDADE: compara se dois valores são iguais
        boolean mesmaIdade = idadeCliente == idadeMinima;
        System.out.println("Mesma idade: " + mesmaIdade); // false

        // DIFERENÇA: compara se dois valores são diferentes
        boolean idadesDiferentes = idadeCliente != idadeMinima;
        System.out.println("Idades diferentes: " + idadesDiferentes); // true

        // MAIOR: verifica se o primeiro é maior que o segundo
        boolean clienteMaisVelho = idadeCliente > idadeMinima;
        System.out.println("Cliente mais velho: " + clienteMaisVelho); // true

        // MENOR OU IGUAL: verifica se o primeiro é menor ou igual
        boolean clienteMaisNovo = idadeCliente <= idadeMinima;
        System.out.println("Cliente mais novo ou igual: " + clienteMaisNovo); // false
    }
}