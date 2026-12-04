package DclassesUtilitarias.array;


public class ExemploOperacoesArray { // Classe principal para testar operações com arrays
    public static void main(String[] args) { // Onde o programa começa a rodar
        String[] frutas = new String[3]; // Cria um array de tamanho fixo 3 (índices 0, 1 e 2)

        frutas[0] = "Maçã"; // Guarda "Maçã" na posição 0
        frutas[1] = "Banana"; // Guarda "Banana" na posição 1
        frutas[2] = "Uva"; // Guarda "Uva" na posição 2

        System.out.println("Segunda fruta: " + frutas[1]); // Lê o valor da posição 1 -> Banana
        System.out.println("Tamanho do array: " + frutas.length); // Mostra quantos espaços existem -> 3

        frutas[1] = "Morango"; // Troca o valor da posição 1 por "Morango"

        for (int i = 0; i < frutas.length; i++) { // Percorre do índice 0 até o último índice
            System.out.println("Posição " + i + ": " + frutas[i]); // Mostra índice e valor atual
        }
    }
}

