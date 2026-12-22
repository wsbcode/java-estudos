package AAOrientacaoObjetos.CencapsulamentoGetSetValidacao.atividade;

public class PessoaExemplo {

    // PRIVATE: atributos escondidos
    private String nomePessoa;
    private int idadePessoa;

    // GETTER: lê o nome
    public String getNomePessoa() {
        return nomePessoa;
    }

    // SETTER COM VALIDAÇÃO: nome não pode ser nulo, vazio nem só espaços
    public void setNomePessoa(String nomePessoa) {
        if (nomePessoa != null && !nomePessoa.isBlank()) {
            this.nomePessoa = nomePessoa;
        } else {
            System.out.println("Nome inválido — valor ignorado");
        }
    }

    // GETTER: lê a idade
    public int getIdadePessoa() {
        return idadePessoa;
    }

    // SETTER COM VALIDAÇÃO: idade entre 0 e 120
    public void setIdadePessoa(int idadePessoa) {
        if (idadePessoa >= 0 && idadePessoa <= 120) {
            this.idadePessoa = idadePessoa;
        } else {
            System.out.println("Digite uma idade entre 0 e 120");
        }
    }

    public static void main(String[] args) {

        PessoaExemplo p1 = new PessoaExemplo();
        PessoaExemplo p2 = new PessoaExemplo();

        // SETTERS VÁLIDOS
        p1.setNomePessoa("Maria");
        p1.setIdadePessoa(15);

        System.out.println("Nome: " + p1.getNomePessoa());
        System.out.println("Idade: " + p1.getIdadePessoa());
        System.out.println("---------------------------");

        // SETTERS INVÁLIDOS: validação rejeita
        p2.setNomePessoa("");
        p2.setIdadePessoa(150);
        System.out.println("---------------------------");
        // Confirma que os valores não foram atribuídos
        System.out.println("Nome p2: " + p2.getNomePessoa());   // null
        System.out.println("Idade p2: " + p2.getIdadePessoa()); // 0
    }
}