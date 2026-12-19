package AAfundamentos.GarrayDeclaracaoAcessoInteracao;

public class ExemploIndiceInvalido {
    public static void main(String[] args) {

        String[] listaNomes = {"Ana", "Bruno", "Carla"};

        // ACESSO VÁLIDO: índices 0, 1, 2
        System.out.println(listaNomes[0]); // Ana
        System.out.println(listaNomes[2]); // Carla

        // ACESSO INVÁLIDO: índice 3 não existe
        // System.out.println(listaNomes[3]); // ❌ ArrayIndexOutOfBoundsException
    }
}
