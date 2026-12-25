package AAOrientacaoObjetos.GmodificadoresDeAcesso;


class ContaExemplo {

    // PUBLIC: qualquer lugar acessa diretamente
    public String titularConta;

    // PRIVATE: só esta classe acessa diretamente
    private double saldoConta;

    // Método public para acessar o private de forma controlada
    public void depositar(double valor) {
        saldoConta += valor;
    }

    public double getSaldo() {
        return saldoConta;
    }
}

public class ExemploPublicPrivate {
    public static void main(String[] args) {
        ContaExemplo conta = new ContaExemplo();

        conta.titularConta = "Ana";     //  public — acessa direto
        // conta.saldoConta = 1000.0;   //  private — erro de compilação

        conta.depositar(1000.0);        //  via método public
        System.out.println(conta.getSaldo()); // 1000.0
    }
}