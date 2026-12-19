package AAfundamentos.HnullENullPointerException;

class Cliente {

    // VALOR PADRÃO: atributo String sem inicialização recebe null
    String nomeCliente;

    void exibirNome() {
        // AQUI: tentar usar nomeCliente.length() causa NullPointerException
        // porque nomeCliente é null
        System.out.println("Nome: " + nomeCliente);
        // System.out.println(nomeCliente.length()); // ❌ NPE
    }
}

public class ExemploNullPadrao {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        // VALOR PADRÃO: nomeCliente é null
        System.out.println("Nome: " + cliente.nomeCliente); // null

        // USO SEGURO: verificar antes de usar
        if (cliente.nomeCliente != null) {
            System.out.println(cliente.nomeCliente.length());
        } else {
            System.out.println("Nome não informado");
        }
    }
}
