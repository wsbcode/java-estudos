package AAfundamentos.GarrayDeclaracaoAcessoInteracao;

public class ExemploIteracaoForEach {

    public static void main(String[] args) {

        String[] listaNomes = {"Ana", "Bruno", "Carla"};

        // FOR-EACH: percorre todos os elementos sem precisar de índice
        // Mais limpo quando você NÃO precisa saber a posição
        for (String nomeAtual : listaNomes) {
            System.out.println("Nome: " + nomeAtual);
        }
    }
}
