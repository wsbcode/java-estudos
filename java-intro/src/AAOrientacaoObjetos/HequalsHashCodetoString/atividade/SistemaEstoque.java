package AAOrientacaoObjetos.HequalsHashCodetoString.atividade;


import java.util.Objects;

class ItemEstoque {
    String codigoBarras;
    int quantidadeEstoque;

    ItemEstoque(String codigoBarras, int quantidadeEstoque) {
        this.codigoBarras = codigoBarras;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    @Override
    public String toString() {
        return "Item{código='" + codigoBarras + "', qtd=" + quantidadeEstoque + "}";
    }

    // EQUALS: mesmo código de barras = mesmo item
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ItemEstoque outro = (ItemEstoque) obj;
        return Objects.equals(codigoBarras, outro.codigoBarras);
    }

    // HASHCODE: baseado no código de barras
    @Override
    public int hashCode() {
        return Objects.hash(codigoBarras);
    }
}

public class SistemaEstoque {
    public static void main(String[] args) {
        ItemEstoque item1 = new ItemEstoque("789123", 50);
        ItemEstoque item2 = new ItemEstoque("789123", 20);
        ItemEstoque item3 = new ItemEstoque("456789", 30);

        System.out.println(item1); // Item{código='789123', qtd=50}
        System.out.println("Item1 == Item2? " + item1.equals(item2)); // true
        System.out.println("Item1 == Item3? " + item1.equals(item3)); // false
    }
}