package AAOrientacaoObjetos.CencapsulamentoGetSetValidacao.atividade;

// CLASSE: molde de um funcionário
class FuncionarioExemplo {

    // PRIVATE: atributos escondidos
    private String nomeFuncionario;
    private double salarioFuncionario;

    // GETTER: lê o nome
    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    // SETTER COM VALIDAÇÃO: nome não pode ser vazio
    public void setNomeFuncionario(String nomeFuncionario) {
        if (nomeFuncionario != null && !nomeFuncionario.isEmpty()) {
            this.nomeFuncionario = nomeFuncionario;
        } else {
            System.out.println("Nome inválido — valor ignorado");
        }
    }

    // GETTER: lê o salário
    public double getSalarioFuncionario() {
        return salarioFuncionario;
    }

    // SETTER COM VALIDAÇÃO: salário não pode ser negativo
    public void setSalarioFuncionario(double salarioFuncionario) {
        if (salarioFuncionario >= 0) {
            this.salarioFuncionario = salarioFuncionario;
        } else {
            System.out.println("Salário inválido — valor ignorado");
        }
    }
}

public class SistemaCadastro {

    public static void main(String[] args) {

        FuncionarioExemplo funcionario = new FuncionarioExemplo();

        // SETTERS VÁLIDOS
        funcionario.setNomeFuncionario("Ana");
        funcionario.setSalarioFuncionario(3000.0);

        System.out.println("Nome: " + funcionario.getNomeFuncionario());
        System.out.println("Salário: " + funcionario.getSalarioFuncionario());

        // SETTERS INVÁLIDOS: validação rejeita
        funcionario.setNomeFuncionario("");
        funcionario.setSalarioFuncionario(-100.0);

        System.out.println("Nome: " + funcionario.getNomeFuncionario());         // Ana
        System.out.println("Salário: " + funcionario.getSalarioFuncionario());   // 3000.0
    }
}