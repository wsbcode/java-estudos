package AAOrientacaoObjetos.EpolimorfismoUpcasting.atividade;

class FuncionarioExemplo {

    void calcularSalario() {
        System.out.println("Salário base");
    }
} // <--- FECHA FuncionarioExemplo AQUI

class GerenteExemplo extends FuncionarioExemplo {

    @Override
    void calcularSalario() {
        System.out.println("Salário gerente");
    }
} // <--- FECHA GerenteExemplo AQUI

public class ExecucaoPolimorfismo {

    public static void main(String[] args) {
        FuncionarioExemplo funcionario = new GerenteExemplo();
        funcionario.calcularSalario(); // Salário gerente
    }
}