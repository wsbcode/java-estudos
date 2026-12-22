package AAOrientacaoObjetos.AclassesObjetoContrutores;

// CLASSE: molde de uma conta bancária
class ContaBancariaExemplo {

    String titularConta;
    double saldoConta;

    // CONSTRUTOR 1: recebe titular e saldo
    ContaBancariaExemplo(String titularConta, double saldoConta) {
        this.titularConta = titularConta;
        this.saldoConta = saldoConta;
    }

    // CONSTRUTOR 2: recebe só o titular (saldo fica padrão 0.0)
    ContaBancariaExemplo(String titularConta) {
        this.titularConta = titularConta;
    }

    // CONSTRUTOR 3: sem parâmetros (tudo padrão)
    ContaBancariaExemplo() {
    }
}

public class ExemploSobrecargaConstrutor {

    public static void main(String[] args) {

        // CHAMADA 1: usa o construtor de 2 parâmetros
        ContaBancariaExemplo conta1 = new ContaBancariaExemplo("Ana", 500.0);
        System.out.println(conta1.titularConta + " - " + conta1.saldoConta); // Ana - 500.0

        // CHAMADA 2: usa o construtor de 1 parâmetro
        ContaBancariaExemplo conta2 = new ContaBancariaExemplo("Bruno");
        System.out.println(conta2.titularConta + " - " + conta2.saldoConta); // Bruno - 0.0

        // CHAMADA 3: usa o construtor sem parâmetros
        ContaBancariaExemplo conta3 = new ContaBancariaExemplo();
        System.out.println(conta3.titularConta + " - " + conta3.saldoConta); // null - 0.0
    }
}