package AAOrientacaoObjetos.BmodificadoresDeAcesso.atividade;

// CLASSE: molde de uma conta bancária
class ContaBancaria {

    // PRIVATE: ninguém de fora acessa o saldo diretamente
    // A única forma de alterar é pelos métodos públicos
    private double saldoConta;
    private String titularConta;

    // CONSTRUTOR: inicializa com o titular
    public ContaBancaria(String titularConta) {
        this.titularConta = titularConta;
        this.saldoConta = 0.0;
    }

    // MÉTODO PUBLIC: depositar com validação
    public void depositar(double valorDeposito) {
        if (valorDeposito > 0) {
            this.saldoConta = this.saldoConta + valorDeposito;
        }
    }

    // MÉTODO PUBLIC: sacar com validação
    public void sacar(double valorSaque) {
        if (valorSaque > 0 && valorSaque <= this.saldoConta) {
            this.saldoConta = this.saldoConta - valorSaque;
        }
    }

    // MÉTODO PUBLIC: consultar saldo
    public double getSaldoConta() {
        return this.saldoConta;
    }
}

public class SistemaBancario {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("Ana");

        // OPERAÇÕES VIA MÉTODOS PÚBLICOS
        conta.depositar(1000.0);
        conta.sacar(200.0);

        System.out.println("Saldo: " + conta.getSaldoConta()); // 800.0

        // ACESSO DIRETO: ❌ erro — saldoConta é private
        // conta.saldoConta = 999999.0;
    }
}