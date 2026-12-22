package AAOrientacaoObjetos.CencapsulamentoGetSetValidacao;

// CLASSE: molde de uma conta bancária
class ContaBancariaExemplo {

    // PRIVATE: atributos escondidos
    private double saldoConta;
    private String titularConta;

    public ContaBancariaExemplo(String titularConta) {
        this.titularConta = titularConta;
    }

    // GETTER: lê o saldo
    public double getSaldoConta() {
        return saldoConta;
    }

    // GETTER CALCULADO: devolve o saldo com rendimento
    // Não é um atributo — é um valor derivado
    public double getSaldoComRendimento() {
        return saldoConta * 1.01;   // 1% de rendimento
    }

    // SETTER: deposita com validação
    public void depositar(double valor) {
        if (valor > 0) {
            saldoConta = saldoConta + valor;
        }
    }

    public String getTitularConta() {
        return titularConta;
    }
}

public class ExemploGetterCalculado {

    public static void main(String[] args) {

        ContaBancariaExemplo conta = new ContaBancariaExemplo("Ana");

        conta.depositar(1000.0);

        System.out.println("Saldo: " + conta.getSaldoConta());             // 1000.0
        System.out.println("Com rendimento: " + conta.getSaldoComRendimento()); // 1010.0
    }
}