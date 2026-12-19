package AAfundamentos.GarrayDeclaracaoAcessoInteracao;

public class ExemploIteracaoFor {
    public static void main(String[] args) {

        String[] listaNomes = {"Ana", "Bruno", "Carla"};

        // FOR COM ÍNDICE: útil quando você precisa do índice
        for (int indice = 0; indice < listaNomes.length; indice++) {
            System.out.println("Índice " + indice + ": " + listaNomes[indice]);
        }
    }
}
