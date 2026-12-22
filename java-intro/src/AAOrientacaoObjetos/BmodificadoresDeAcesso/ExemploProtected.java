package AAOrientacaoObjetos.BmodificadoresDeAcesso;

// CLASSE BASE: molde de um veículo
class VeiculoExemplo {

    // PROTECTED: acessível no mesmo pacote e por subclasses
    protected String modeloVeiculo;

    public String getModeloVeiculo() {
        return modeloVeiculo;
    }
}

// SUBCLASSE: herda de VeiculoExemplo
class CarroExemplo extends VeiculoExemplo {

    void definirModelo(String modeloRecebido) {
        // ACESSO PROTECTED: ✅ permitido — é subclasse
        this.modeloVeiculo = modeloRecebido;
    }
}

public class ExemploProtected {

    public static void main(String[] args) {

        CarroExemplo carro = new CarroExemplo();
        carro.definirModelo("Civic");

        System.out.println(carro.getModeloVeiculo()); // Civic
    }
}
