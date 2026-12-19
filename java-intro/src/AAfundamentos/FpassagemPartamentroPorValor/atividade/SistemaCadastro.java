package AAfundamentos.FpassagemPartamentroPorValor.atividade;

class ClienteCadastro {
    String nomeCliente;
}

public class SistemaCadastro {

    // MÉTODO 1: altera o CONTEÚDO do objeto (afeta o original)
    static void alterarConteudo(ClienteCadastro clienteRecebido) {
        clienteRecebido.nomeCliente = "Nome Alterado";
    }

    // MÉTODO 2: reatribui a REFERÊNCIA (NÃO afeta o original)
    static void trocarReferencia(ClienteCadastro clienteRecebido) {
        clienteRecebido = new ClienteCadastro();
        clienteRecebido.nomeCliente = "Novo Objeto";
    }

    public static void main(String[] args) {

        ClienteCadastro cliente = new ClienteCadastro();
        cliente.nomeCliente = "Nome Original";

        // CHAMADA 1: altera o conteúdo — afeta o original
        alterarConteudo(cliente);
        System.out.println("Após alterarConteudo: " + cliente.nomeCliente); // Nome Alterado

        // CHAMADA 2: reatribui a referência — NÃO afeta o original
        trocarReferencia(cliente);
        System.out.println("Após trocarReferencia: " + cliente.nomeCliente); // Nome Alterado (continua)
    }
}