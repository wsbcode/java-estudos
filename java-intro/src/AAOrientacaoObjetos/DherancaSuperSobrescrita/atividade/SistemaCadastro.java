// SUPERCLASSE: molde de funcionário
class FuncionarioCadastro {

    String nomeFuncionario;
    double salarioBase;

    // CONSTRUTOR DA SUPERCLASSE
    FuncionarioCadastro(String nomeFuncionario, double salarioBase) {
        this.nomeFuncionario = nomeFuncionario;
        this.salarioBase = salarioBase;
    }

    // MÉTODO: será sobrescrito
    void calcularSalario() {
        System.out.println("Salário: " + salarioBase);
    }
}

// SUBCLASSE: herda de FuncionarioCadastro
class GerenteCadastro extends FuncionarioCadastro {

    double bonusGerente;

    // CONSTRUTOR DA SUBCLASSE
    GerenteCadastro(String nomeFuncionario, double salarioBase, double bonusGerente) {
        // SUPER: chama o construtor da superclasse
        super(nomeFuncionario, salarioBase);
        this.bonusGerente = bonusGerente;
    }

    // SOBRESCRITA: redefine o método da superclasse
    @Override
    void calcularSalario() {
        // SUPER.METODO: chama a versão da superclasse
        super.calcularSalario();
        System.out.println("Bônus: " + bonusGerente);
    }
}

public class SistemaCadastro {

    public static void main(String[] args) {

        // FUNCIONÁRIO COMUM
        FuncionarioCadastro funcionario = new FuncionarioCadastro("Ana", 3000.0);
        System.out.println("Funcionário: " + funcionario.nomeFuncionario);
        funcionario.calcularSalario();

        System.out.println("---");

        // GERENTE: herda e sobrescreve
        GerenteCadastro gerente = new GerenteCadastro("Bruno", 5000.0, 1000.0);
        System.out.println("Gerente: " + gerente.nomeFuncionario);
        gerente.calcularSalario();
    }
}