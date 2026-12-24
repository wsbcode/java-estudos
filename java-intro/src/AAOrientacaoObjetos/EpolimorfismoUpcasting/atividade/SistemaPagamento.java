package AAOrientacaoObjetos.EpolimorfismoUpcasting.atividade;


class FormaPagamento {
    void processarPagamento(double valor) {
        System.out.println("Processando pagamento genérico: " + valor);
    }
}

class PagamentoCartao extends FormaPagamento {
    @Override
    void processarPagamento(double valor) {
        System.out.println("Pagando com cartão: " + valor);
    }
}

class PagamentoPix extends FormaPagamento {
    @Override
    void processarPagamento(double valor) {
        System.out.println("Pagando com Pix: " + valor);
    }
}

public class SistemaPagamento {

    // MÉTODO POLIMÓRFICO: aceita qualquer subclasse de FormaPagamento
    static void finalizarCompra(FormaPagamento formaPagamento, double valor) {
        formaPagamento.processarPagamento(valor);
    }

    public static void main(String[] args) {

        // UPCASTING: cada objeto é passado como FormaPagamento
        FormaPagamento pagamentoCartao = new PagamentoCartao();
        FormaPagamento pagamentoPix = new PagamentoPix();

        // POLIMORFISMO: o método executa conforme o objeto real
        finalizarCompra(pagamentoCartao, 100.0); // Pagando com cartão: 100.0
        finalizarCompra(pagamentoPix, 50.0);     // Pagando com Pix: 50.0
    }
}