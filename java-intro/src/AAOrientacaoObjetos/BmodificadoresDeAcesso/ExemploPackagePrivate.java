package AAOrientacaoObjetos.BmodificadoresDeAcesso;

// CLASSE: molde de um aluno
class AlunoExemplo {

    // PACKAGE-PRIVATE: sem modificador — só o mesmo pacote acessa
    String nomeAluno;

    // PACKAGE-PRIVATE: método também sem modificador
    void exibirNome() {
        System.out.println("Nome: " + nomeAluno);
    }
}

public class ExemploPackagePrivate {

    public static void main(String[] args) {

        AlunoExemplo aluno = new AlunoExemplo();

        // ACESSO PACKAGE-PRIVATE: ✅ permitido — mesma classe está no mesmo pacote
        aluno.nomeAluno = "Ana";
        aluno.exibirNome(); // Nome: Ana
    }
}