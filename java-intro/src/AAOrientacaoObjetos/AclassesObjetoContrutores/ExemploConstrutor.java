package AAOrientacaoObjetos.AclassesObjetoContrutores;

// CLASSE: molde de um aluno
class AlunoExemplo {

    String nomeAluno;
    int idadeAluno;

    // CONSTRUTOR: inicializa o objeto quando é criado
    // Mesmo nome da classe, sem tipo de retorno
    AlunoExemplo(String nomeRecebido, int idadeRecebida) {
        nomeAluno = nomeRecebido;
        idadeAluno = idadeRecebida;
    }
}

public class ExemploConstrutor {

    public static void main(String[] args) {

        // CRIAÇÃO: passa os valores direto no new
        AlunoExemplo aluno = new AlunoExemplo("Ana", 20);

        System.out.println("Nome: " + aluno.nomeAluno);   // Ana
        System.out.println("Idade: " + aluno.idadeAluno); // 20
    }
}