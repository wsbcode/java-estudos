package AAfundamentos.AvariavelConstanteFinalValoresPadrao;

class Cliente {
    // VALORES PADRÃO: atributos sem inicialização recebem valor automático
    int idadeCliente;        // aqui o valor padrão é 0
    double saldoCliente;     // aqui o valor padrão é 0.0
    boolean clienteAtivo;    // aqui o valor padrão é false
    String nomeCliente;      // aqui o valor padrão é null

}

public class ExemploValoresPadrao {
    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        System.out.println("Idade: " + cliente.idadeCliente);       // 0
        System.out.println("Saldo: " + cliente.saldoCliente);       // 0.0
        System.out.println("Ativo: " + cliente.clienteAtivo);       // false
        System.out.println("Nome: " + cliente.nomeCliente);         // null

    }
}

