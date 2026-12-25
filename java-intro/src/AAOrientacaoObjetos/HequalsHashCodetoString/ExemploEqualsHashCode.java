package AAOrientacaoObjetos.HequalsHashCodetoString;


import java.util.Objects;

class ProdutoExemplo {
    String codigoProduto;
    String nomeProduto;

    ProdutoExemplo(String codigoProduto, String nomeProduto) {
        this.codigoProduto = codigoProduto;
        this.nomeProduto = nomeProduto;
    }

    // EQUALS: diz quando dois objetos são iguais em conteúdo
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ProdutoExemplo outro = (ProdutoExemplo) obj;
        return Objects.equals(codigoProduto, outro.codigoProduto);
    }

    // HASHCODE: gera código numérico baseado nos mesmos campos do equals
    @Override
    public int hashCode() {
        return Objects.hash(codigoProduto);
    }
}

public class ExemploEqualsHashCode {
    public static void main(String[] args) {
        ProdutoExemplo p1 = new ProdutoExemplo("A1", "Caderno");
        ProdutoExemplo p2 = new ProdutoExemplo("A1", "Caderno");

        // SEM equals, daria false (são objetos diferentes na memória)
        // COM equals, dá true (mesmo código)
        System.out.println("Iguais? " + p1.equals(p2)); // true
        System.out.println("Mesmo hash? " + (p1.hashCode() == p2.hashCode())); // true
    }
}