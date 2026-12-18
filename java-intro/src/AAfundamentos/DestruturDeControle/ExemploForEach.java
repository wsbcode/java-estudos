package AAfundamentos.DestruturDeControle;

public class ExemploForEach {
    public static void main(String[] args) {

        // ARRAY: lista de nomes
        String[] listaNomes = {"Ana", "Bruno", "Carla"};

        // FOR-EACH: percorre todos os elementos sem precisar de índice
        // "nomeAtual" recebe cada elemento do array, um por vez
        for (String nomeAtual : listaNomes) {
            System.out.println("Nome: " + nomeAtual);
        }
    }
}
