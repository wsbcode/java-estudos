package AAOrientacaoObjetos.EpolimorfismoUpcasting;


class ContaExemplo {
    void exibirTipo() {
        System.out.println("Conta genérica");
    }
}

class ContaPoupancaExemplo extends ContaExemplo {
    @Override
    void exibirTipo() {
        System.out.println("Conta poupança");
    }

    void renderJuros() {
        System.out.println("Rendendo juros");
    }
}

public class ExemploLimitacaoUpcasting {
    public static void main(String[] args) {

        // UPCASTING: variável é do tipo superclasse
        ContaExemplo conta = new ContaPoupancaExemplo();

        // POLIMORFISMO: método sobrescrito funciona
        conta.exibirTipo(); // Conta poupança

        // LIMITAÇÃO: não consegue chamar método exclusivo da subclasse
        // conta.renderJuros(); // ❌ erro: método não existe em ContaExemplo
    }
}
