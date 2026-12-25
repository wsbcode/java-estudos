package AAOrientacaoObjetos.LdiferencaEqualEigualIgual;


import java.util.Objects;

class ClienteExemplo {
    String nomeCliente;

    ClienteExemplo(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    // EQUALS: compara o conteúdo (nome)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ClienteExemplo outro = (ClienteExemplo) o;
        return Objects.equals(nomeCliente, outro.nomeCliente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCliente);
    }
}

public class ExemploObjetoProprio {

    public static void main(String[] args) {

        ClienteExemplo cliente1 = new ClienteExemplo("Ana");
        ClienteExemplo cliente2 = new ClienteExemplo("Ana");

        // == : objetos diferentes na memória → false
        System.out.println("== : " + (cliente1 == cliente2));        // false

        // EQUALS: mesmo conteúdo (nome) → true
        System.out.println("equals: " + cliente1.equals(cliente2));  // true
    }
}