package AAfundamentos.FpassagemPartamentroPorValor;

class Cliente1 {
    String nomeCliente;
}

public class ExemploPassagemObjeto {

    // MÉTODO: recebe uma cópia da REFERÊNCIA
    // Mas a referência aponta para o MESMO objeto
    static void alterarNome(Cliente1 clienteRecebido) {
        clienteRecebido.nomeCliente = "Novo Nome";  // altera o CONTEÚDO do objeto
    }

    public static void main(String[] args) {

        Cliente1 cliente = new Cliente1();
        cliente.nomeCliente = "Nome Original";

        // CHAMADA: passa a referência (copiada) para o método
        alterarNome(cliente);

        // FORA: o conteúdo do objeto MUDOU
        System.out.println("Nome: " + cliente.nomeCliente); // Novo Nome
    }
}