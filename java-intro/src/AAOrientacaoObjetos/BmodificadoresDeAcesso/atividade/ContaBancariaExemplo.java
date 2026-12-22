package AAOrientacaoObjetos.BmodificadoresDeAcesso.atividade;

public class ContaBancariaExemplo {

    // PRIVATE: só esta classe acessa diretamente
    private double saldoConta;
    private String titularConta;

    // CONSTRUTOR: inicializa o titular
    public ContaBancariaExemplo(String titularConta) {
        this.titularConta = titularConta;
    }

    // MÉTODO PUBLIC: depositar com validação
    public void depositar(double valor) {
        if (valor > 0) {
            saldoConta = saldoConta + valor;
            System.out.println("Valor depositado: " + valor);
            System.out.println("Saldo atual: " + saldoConta);
        }
    }

    // MÉTODO PUBLIC: sacar com validação
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldoConta) {
            saldoConta = saldoConta - valor;
            System.out.println("Valor sacado: " + valor);
            System.out.println("Saldo atual: " + saldoConta);
        } else {
            System.out.println("Saque inválido");
        }
    }

    // MÉTODO PUBLIC: consultar saldo
    public double getSaldoConta() {
        return saldoConta;
    }

    // MÉTODO PUBLIC: consultar titular
    public String getTitularConta() {
        return titularConta;
    }

    public static void main(String[] args) {

        ContaBancariaExemplo conta = new ContaBancariaExemplo("Ana");

        conta.depositar(50.0);
        conta.sacar(230.0);

        System.out.println("Titular: " + conta.getTitularConta());
        System.out.println("Saldo em conta: " + conta.getSaldoConta());
    }
}