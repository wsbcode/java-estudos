package AAOrientacaoObjetos.AclassesObjetoContrutores.atividade;

// CLASSE: molde de um funcionário
class FuncionarioExemplo {

    String nomeFuncionario;
    double salarioFuncionario;

    // CONSTRUTOR: inicializa e valida
    FuncionarioExemplo(String nomeFuncionario, double salarioFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
        this.salarioFuncionario = salarioFuncionario;

        // VALIDAÇÃO: se salário for negativo, corrige para 0
        if (this.salarioFuncionario < 0) {
            this.salarioFuncionario = 0;
        }
    }

    // MÉTODO: exibe os dados do funcionário
    void exibirDados() {
        System.out.println("Nome: " + this.nomeFuncionario);
        System.out.println("Salário: " + this.salarioFuncionario);
    }
}

public class SistemaCadastro {

    public static void main(String[] args) {

        // OBJETO 1: dados válidos
        FuncionarioExemplo funcionario1 = new FuncionarioExemplo("Ana", 3000.0);
        funcionario1.exibirDados();

        // OBJETO 2: salário inválido — construtor corrige para 0
        FuncionarioExemplo funcionario2 = new FuncionarioExemplo("Bruno", -500.0);
        funcionario2.exibirDados();
    }
}