package AAOrientacaoObjetos.CencapsulamentoGetSetValidacao;


// CLASSE: molde de um aluno
class AlunoExemplo {

    // PRIVATE: atributos escondidos
    private String nomeAluno;
    private int idadeAluno;

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public int getIdadeAluno() {
        return idadeAluno;
    }

    // SETTER COM VALIDAÇÃO: rejeita idade negativa
    public void setIdadeAluno(int idadeAluno) {
        if (idadeAluno >= 0) {
            this.idadeAluno = idadeAluno;
        } else {
            System.out.println("Idade inválida — valor ignorado");
        }
    }
}

public class ExemploSetterValidacao {

    public static void main(String[] args) {

        AlunoExemplo aluno = new AlunoExemplo();

        // SETTER VÁLIDO: atribui normalmente
        aluno.setIdadeAluno(20);
        System.out.println("Idade: " + aluno.getIdadeAluno()); // 20

        // SETTER INVÁLIDO: validação rejeita
        aluno.setIdadeAluno(-5);
        System.out.println("Idade: " + aluno.getIdadeAluno()); // 20 (não mudou)
    }
}