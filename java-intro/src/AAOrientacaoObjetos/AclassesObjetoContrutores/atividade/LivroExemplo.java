package AAOrientacaoObjetos.AclassesObjetoContrutores.atividade;

public class LivroExemplo {

    String tituloLivro;
    double precoLivro;

    // CONSTRUTOR: inicializa o objeto com título e preço
    LivroExemplo(String tituloLivro, double precoLivro) {
        this.tituloLivro = tituloLivro;
        this.precoLivro = precoLivro;
    }

    // SOBRECARGA: mesmo nome, mas recebe só o título
    // precoLivro fica com o valor padrão 0.0 automaticamente
    LivroExemplo(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }

    // MÉTODO: exibe os dados do livro
    void exibirDetalhes() {
        System.out.println("Título: " + tituloLivro);
        System.out.println("Preço: " + precoLivro);
    }

    public static void main(String[] args) {

        LivroExemplo livroComPreco = new LivroExemplo("Clean Code", 29.99);
        LivroExemplo livroSemPreco = new LivroExemplo("Clean Code");

        livroComPreco.exibirDetalhes();
        livroSemPreco.exibirDetalhes();
    }
}