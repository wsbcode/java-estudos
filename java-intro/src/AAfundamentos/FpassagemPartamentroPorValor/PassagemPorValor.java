package AAfundamentos.FpassagemPartamentroPorValor;

public class PassagemPorValor {
    static void tentarMudarNumero(int x) {   // (1)
        x = 99;                              // (2)
    }

    static void mudarConteudo(int[] lista) { // (3)
        lista[0] = 99;                       // (4)
    }

    static void trocarLista(int[] lista) {   // (5)
        lista = new int[]{7, 7, 7};          // (6)
    }

    public static void main(String[] args) {
        int numero = 5;
        tentarMudarNumero(numero);           // (7)
        System.out.println(numero);          // (8)

        int[] array = {1, 2, 3};
        mudarConteudo(array);                // (9)
        System.out.println(array[0]);        // (10)

        trocarLista(array);                  // (11)
        System.out.println(array[0]);        // (12)
    }
}
