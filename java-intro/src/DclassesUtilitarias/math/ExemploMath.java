package DclassesUtilitarias.math;

public class ExemploMath { // Classe principal para testar a classe Math
    public static void main(String[] args) { // Onde o programa começa a rodar
        System.out.println(Math.max(10, 25)); // Mostra o maior número entre 10 e 25 -> 25
        System.out.println(Math.min(10, 25)); // Mostra o menor número entre 10 e 25 -> 10
        System.out.println(Math.abs(-15)); // Tira o sinal negativo e deixa positivo -> 15
        System.out.println(Math.pow(2, 3)); // Calcula 2 elevado a 3 (2 * 2 * 2) -> 8.0
        System.out.println(Math.sqrt(16)); // Calcula a raiz quadrada de 16 -> 4.0
        System.out.println(Math.round(4.7)); // Arredonda para o inteiro mais próximo -> 5
    }
}
