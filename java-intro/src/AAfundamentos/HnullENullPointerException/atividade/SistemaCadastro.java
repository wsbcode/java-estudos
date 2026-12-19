package AAfundamentos.HnullENullPointerException.atividade;

class ClienteCadastro {

    // VALOR PADRÃO: nomeCliente é null
    String nomeCliente;
    int idadeCliente; // valor padrão: 0

    // MÉTODO: exibe o nome com segurança
    void exibirNomeComSeguranca() {

        // VERIFICAÇÃO: só usa o método se não for null
        if (nomeCliente != null) {
            System.out.println("Nome: " + nomeCliente.toUpperCase());
        } else {
            System.out.println("Cliente sem nome cadastrado");
        }
    }
}

public class SistemaCadastro {

    public static void main(String[] args) {

        ClienteCadastro cliente = new ClienteCadastro();

        // CHAMADA 1: nome é null — exibe aviso
        cliente.exibirNomeComSeguranca(); // Cliente sem nome cadastrado

        // ATRIBUIÇÃO: agora o nome existe
        cliente.nomeCliente = "Ana";

        // CHAMADA 2: nome existe — exibe em maiúsculo
        cliente.exibirNomeComSeguranca(); // Nome: ANA
    }
}
