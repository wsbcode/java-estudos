package AAOrientacaoObjetos.AclassesObjetoContrutores;


// CLASSE: molde que define o que todo produto tem
class ProdutoExemplo {

    // ATRIBUTOS: cada objeto terá seus próprios valores
    String nomeProduto;
    double precoProduto;
}

public class ExemploClasseObjeto {

    public static void main(String[] args) {

        // OBJETO 1: criado com new, tem seus próprios valores
        ProdutoExemplo primeiroProduto = new ProdutoExemplo();
        primeiroProduto.nomeProduto = "Caderno";
        primeiroProduto.precoProduto = 15.90;

        // OBJETO 2: outro objeto, valores independentes
        ProdutoExemplo segundoProduto = new ProdutoExemplo();
        segundoProduto.nomeProduto = "Caneta";
        segundoProduto.precoProduto = 2.50;

        System.out.println(primeiroProduto.nomeProduto); // Caderno
        System.out.println(segundoProduto.nomeProduto);  // Caneta
    }
}