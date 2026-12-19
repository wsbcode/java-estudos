package AAfundamentos.GarrayDeclaracaoAcessoInteracao.atividade;

public class SistemaNotas {
    public static void main(String[] args) {

        // ARRAY DE NOTAS: tamanho fixo de 4
        double[] listaNotas = {7.5, 8.0, 6.5, 9.0};

        // SOMA: percorre o array acumulando os valores
        double somaNotas = 0;
        for (double notaAtual : listaNotas) {
            somaNotas = somaNotas + notaAtual;
        }

        // MÉDIA: soma dividida pelo tamanho
        double mediaTurma = somaNotas / listaNotas.length;
        System.out.println("Média da turma: " + mediaTurma); // 7.75

        // ITERAÇÃO COM ÍNDICE: exibe cada nota com a posição
        for (int indice = 0; indice < listaNotas.length; indice++) {
            System.out.println("Nota " + (indice + 1) + ": " + listaNotas[indice]);
        }
    }
}
