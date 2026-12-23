package AAOrientacaoObjetos.DherancaSuperSobrescrita.atividade;

// SUPERCLASSE: public — dá nome ao arquivo
public class PessoaExemplo {

    String nomePessoa;

    PessoaExemplo(String nomePessoa) {
        this.nomePessoa = nomePessoa;
    }

    void exibirDados() {
        System.out.println("Nome: " + nomePessoa);
    }
}

// SUBCLASSE: sem public
class AlunoExemplo extends PessoaExemplo {

    String cursoAluno;

    AlunoExemplo(String nomePessoa, String cursoAluno) {
        super(nomePessoa);
        this.cursoAluno = cursoAluno;
    }

    @Override
    void exibirDados() {
        super.exibirDados();
        System.out.println("Curso: " + cursoAluno);
    }
}

// CLASSE PRINCIPAL: sem public
class SistemaCadastro {

    public static void main(String[] args) {
        AlunoExemplo aluno = new AlunoExemplo("Ana", "ADS");
        aluno.exibirDados();
    }
}
