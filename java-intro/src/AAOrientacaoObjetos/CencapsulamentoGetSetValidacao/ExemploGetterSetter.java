package AAOrientacaoObjetos.CencapsulamentoGetSetValidacao;

// CLASSE: molde de um produto
class ProdutoExemplo {

    // PRIVATE: ninguém acessa diretamente de fora
    private String nomeProduto;
    private double precoProduto;

    // GETTER: lê o nome do produto
    public String getNomeProduto() {
        return nomeProduto;
    }

    // SETTER: altera o nome do produto
    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    // GETTER: lê o preço do produto
    public double getPrecoProduto() {
        return precoProduto;
    }

    // SETTER: altera o preço do produto
    public void setPrecoProduto(double precoProduto) {
        this.precoProduto = precoProduto;
    }
}

public class ExemploGetterSetter {

    public static void main(String[] args) {

        ProdutoExemplo produto = new ProdutoExemplo();

        // USO DO SETTER: define os valores
        produto.setNomeProduto("Caderno");
        produto.setPrecoProduto(15.90);

        // USO DO GETTER: lê os valores
        System.out.println("Nome: " + produto.getNomeProduto());   // Caderno
        System.out.println("Preço: " + produto.getPrecoProduto()); // 15.9

        // ACESSO DIRETO:  erro — atributos são private
        // produto.nomeProduto = "Caneta";
    }
}