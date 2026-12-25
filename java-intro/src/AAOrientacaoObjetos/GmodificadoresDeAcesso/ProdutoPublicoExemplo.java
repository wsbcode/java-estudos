package AAOrientacaoObjetos.GmodificadoresDeAcesso;


// PACKAGE-PRIVATE: sem public — só o mesmo pacote acessa
class ProdutoExemplo {
    String nomeProduto;
}

// PUBLIC: dá nome ao arquivo (ProdutoPublicoExemplo.java)
public class ProdutoPublicoExemplo {
    public static void main(String[] args) {
        ProdutoExemplo produto = new ProdutoExemplo();
        produto.nomeProduto = "Caderno"; // ✅ mesmo pacote
        System.out.println(produto.nomeProduto);
    }
}
