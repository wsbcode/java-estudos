package AAOrientacaoObjetos.FinterfaceImplements;


interface PagavelExemplo {
    void pagar(double valor);
}

class PagamentoCartaoExemplo implements PagavelExemplo {

    @Override
    public void pagar(double valor) {
        System.out.println("Pago com cartão: " + valor);
    }
}

class PagamentoPixExemplo implements PagavelExemplo {

    @Override
    public void pagar(double valor) {
        System.out.println("Pago com Pix: " + valor);
    }
}

public class ExemploUpcastingInterface {

    public static void main(String[] args) {

        // UPCASTING: variável do tipo INTERFACE recebe objeto da classe
        PagavelExemplo pagamento1 = new PagamentoCartaoExemplo();
        PagavelExemplo pagamento2 = new PagamentoPixExemplo();

        // POLIMORFISMO: chama o método da classe real
        pagamento1.pagar(100.0); // Pago com cartão: 100.0
        pagamento2.pagar(50.0);  // Pago com Pix: 50.0
    }
}