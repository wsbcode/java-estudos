package AAOrientacaoObjetos.BmodificadoresDeAcesso;

// CLASSE: molde de uma conta bancária
class ContaBancariaExemplo {

    // PRIVATE: só esta classe pode acessar diretamente
    // Ninguém de fora consegue ler ou alterar
    private double saldoConta;

    // MÉTODO PUBLIC: forma controlada de acessar o saldo
    public double getSaldoConta() {
        return saldoConta;
    }

    // MÉTODO PUBLIC: forma controlada de depositar
    public void depositar(double valorDeposito) {
        if (valorDeposito > 0) {
            saldoConta = saldoConta + valorDeposito;
        }
    }
}

public class ExemploPrivate {

    public static void main(String[] args) {

        ContaBancariaExemplo conta = new ContaBancariaExemplo();

        // ACESSO DIRETO: erro — saldoConta é private
        // conta.saldoConta = 1000.0;

        // ACESSO VIA MÉTODO: permitido
        conta.depositar(500.0);
        System.out.println("Saldo: " + conta.getSaldoConta()); // 500.0
    }
}