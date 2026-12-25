package AAOrientacaoObjetos.GmodificadoresDeAcesso.atividade;



class BancoExemplo {

    // PUBLIC: qualquer um lê o titular
    public String titularConta;

    // PRIVATE: ninguém mexe no saldo diretamente
    private double saldoConta;

    public void depositar(double valor) {
        if (valor > 0) {
            saldoConta += valor;
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldoConta) {
            saldoConta -= valor;
        }
    }

    public double getSaldo() {
        return saldoConta;
    }
}

public class SistemaBanco {
    public static void main(String[] args) {
        BancoExemplo conta = new BancoExemplo();
        conta.titularConta = "Ana";
        conta.depositar(500.0);
        conta.sacar(200.0);
        System.out.println("Titular: " + conta.titularConta); // Ana
        System.out.println("Saldo: " + conta.getSaldo());     // 300.0
    }
}