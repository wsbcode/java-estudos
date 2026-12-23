package AAOrientacaoObjetos.DherancaSuperSobrescrita;

// SUPERCLASSE: molde de funcionário
class FuncionarioExemplo {

    String nomeFuncionario;

    // MÉTODO: será sobrescrito pela subclasse
    void calcularSalario() {
        System.out.println("Salário base do funcionário");
    }
}

// SUBCLASSE: herda de FuncionarioExemplo
class GerenteExemplo extends FuncionarioExemplo {

    // SOBRESCRITA: redefine o método da superclasse
    // @Override avisa o compilador que é uma sobrescrita
    @Override
    void calcularSalario() {
        System.out.println("Salário do gerente com bônus");
    }
}

public class ExemploSobrescrita {

    public static void main(String[] args) {

        GerenteExemplo gerente = new GerenteExemplo();

        // CHAMA O MÉTODO SOBRESCRITO: da subclasse
        gerente.calcularSalario(); // Salário do gerente com bônus
    }
}
