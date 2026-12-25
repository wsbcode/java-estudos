package AAOrientacaoObjetos.HequalsHashCodetoString;



import java.util.Objects;

class AlunoExemplo {
    int matriculaAluno;
    String nomeAluno;

    AlunoExemplo(int matriculaAluno, String nomeAluno) {
        this.matriculaAluno = matriculaAluno;
        this.nomeAluno = nomeAluno;
    }

    // TOSTRING: texto legível
    @Override
    public String toString() {
        return "Aluno[matrícula=" + matriculaAluno + ", nome=" + nomeAluno + "]";
    }

    // EQUALS: dois alunos são iguais se têm a mesma matrícula
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        AlunoExemplo outro = (AlunoExemplo) obj;
        return matriculaAluno == outro.matriculaAluno;
    }

    // HASHCODE: baseado na matrícula
    @Override
    public int hashCode() {
        return Objects.hash(matriculaAluno);
    }
}

public class ExemploCombinado {
    public static void main(String[] args) {
        AlunoExemplo aluno1 = new AlunoExemplo(101, "Ana");
        AlunoExemplo aluno2 = new AlunoExemplo(101, "Ana Silva");

        System.out.println(aluno1);                  // Aluno[matrícula=101, nome=Ana]
        System.out.println("Iguais? " + aluno1.equals(aluno2)); // true (mesma matrícula)
    }
}