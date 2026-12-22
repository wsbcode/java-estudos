package AAOrientacaoObjetos.BmodificadoresDeAcesso;

// CLASSE: molde de um produto
class ProdutoExemplo {

    // PUBLIC: qualquer classe de qualquer pacote pode acessar
    public String nomeProduto;
    public double precoProduto;
}

public class ExemploPublic {

    public static void main(String[] args) {

        ProdutoExemplo produto = new ProdutoExemplo();

        // ACESSO DIRETO: ✅ permitido — atributos são public
        produto.nomeProduto = "Caderno";
        produto.precoProduto = 15.90;

        System.out.println(produto.nomeProduto); // Caderno
        System.out.println(produto.precoProduto); // 15.9
    }
}
