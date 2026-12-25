package AAOrientacaoObjetos.GmodificadoresDeAcesso.atividade;

class Celular {
    // PUBLIC: qualquer um acessa diretamente
    public String modeloCelular;

    // PRIVATE: só esta classe acessa diretamente
    private double precoCelular;

    // SETTER COM VALIDAÇÃO: só aceita preço maior que zero
    public void definirPreco(double valor) {
        if (valor > 0) {
            precoCelular = valor;
        }
    }

    // GETTER: lê o preço
    public double getPrecoCelular() {
        return precoCelular;
    }
}

public class CelularExemplo {
    public static void main(String[] args) {
        Celular celular = new Celular();

        // PUBLIC: acesso direto
        celular.modeloCelular = "Galaxy S23";

        // PRIVATE: acesso só via método
        celular.definirPreco(1000.0);

        // TENTATIVA DE ACESSO DIRETO (comentado):
        // celular.precoCelular = 500.0; // ❌ erro: precoCelular é private

        System.out.println("Modelo: " + celular.modeloCelular);
        System.out.println("Preço: " + celular.getPrecoCelular());
    }
}