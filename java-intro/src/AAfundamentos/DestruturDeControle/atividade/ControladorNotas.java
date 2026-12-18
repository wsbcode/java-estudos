package AAfundamentos.DestruturDeControle.atividade;

public class ControladorNotas {
    public static void main(String[] args) {

        // IF/ELSE IF/ELSE: classifica a nota
        int notaAluno = 10;

        if (notaAluno < 5) {
            System.out.println("Aluno Reprovado");
        } else if (notaAluno <= 6) {          // já sabemos que é >= 5
            System.out.println("Aluno em Recuperação");
        } else {                              // nota >= 7
            System.out.println("Aluno Aprovado");
        }

        // SWITCH: escolhe a opção do menu
        int opcaoMenu = 2;

        switch (opcaoMenu) {
            case 1:
                System.out.println("Cadastro");
                break;
            case 2:
                System.out.println("Listar");
                break;
            case 3:
                System.out.println("Sair");
                break;
            default:
                System.out.println("Opção inválida");
                break;
        }

        // FOR-EACH: percorre a lista de alunos
        String[] listaAlunos = {"Ana", "Bruno", "Carla"};
        for (String aluno : listaAlunos) {
            System.out.println(aluno);
        }

        // WHILE: imprime de 1 a 5
        int contador = 1;
        while (contador <= 5) {
            System.out.println(contador);
            contador++;
        }
    }
}