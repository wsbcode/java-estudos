package AAOrientacaoObjetos.DherancaSuperSobrescrita;

// SUPERCLASSE: molde de conta bancária
class ContaBancariaExemplo {

    double saldoConta;

    void exibirSaldo() {
        System.out.println("Saldo: " + saldoConta);
    }
}

// SUBCLASSE: herda de ContaBancariaExemplo
class ContaPoupancaExemplo extends ContaBancariaExemplo {

    double taxaRendimento;

    // SOBRESCRITA: redefine o método da superclasse
    @Override
    void exibirSaldo() {
        // SUPER.METODO: chama a versão da superclasse
        super.exibirSaldo();
        System.out.println("Taxa de rendimento: " + taxaRendimento);
    }
}

public class ExemploSuperMetodo {

    public static void main(String[] args) {

        ContaPoupancaExemplo conta = new ContaPoupancaExemplo();

        conta.saldoConta = 1000.0;
        conta.taxaRendimento = 0.01;

        // CHAMA O MÉTODO SOBRESCRITO: que também chama a versão da superclasse
        conta.exibirSaldo();
    }
}