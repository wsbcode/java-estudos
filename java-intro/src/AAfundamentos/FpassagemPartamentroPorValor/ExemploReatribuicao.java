package AAfundamentos.FpassagemPartamentroPorValor;

class Cliente {
    String nomeCliente;
}

public class ExemploReatribuicao {

    // MÉTODO: recebe uma cópia da referência
    static void trocarReferencia(Cliente clienteRecebido) {
        // REATRIBUIÇÃO: agora o parâmetro aponta para OUTRO objeto
        // Isso NÃO afeta o objeto original fora do método
        clienteRecebido = new Cliente();
        clienteRecebido.nomeCliente = "Outro Cliente";
    }

    public static void main(String[] args) {

        Cliente cliente = new Cliente();
        cliente.nomeCliente = "Nome Original";

        // CHAMADA: passa a referência (copiada)
        trocarReferencia(cliente);

        // FORA: o original NÃO mudou
        System.out.println("Nome: " + cliente.nomeCliente); // Nome Original
    }
}