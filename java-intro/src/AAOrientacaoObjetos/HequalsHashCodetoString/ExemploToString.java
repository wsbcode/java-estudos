package AAOrientacaoObjetos.HequalsHashCodetoString;



class PessoaExemplo {
    String nomePessoa;
    int idadePessoa;

    PessoaExemplo(String nomePessoa, int idadePessoa) {
        this.nomePessoa = nomePessoa;
        this.idadePessoa = idadePessoa;
    }

    // TO STRING: define como o objeto vira texto
    @Override
    public String toString() {
        return "Pessoa{nome='" + nomePessoa + "', idade=" + idadePessoa + "}";
    }
}

public class ExemploToString {
    public static void main(String[] args) {
        PessoaExemplo pessoa = new PessoaExemplo("Ana", 25);

        // Sem toString, imprimiria algo como PessoaExemplo@5acf9800
        System.out.println(pessoa); // Pessoa{nome='Ana', idade=25}
    }
}