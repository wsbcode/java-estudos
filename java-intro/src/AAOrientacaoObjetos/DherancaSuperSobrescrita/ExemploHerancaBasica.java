package AAOrientacaoObjetos.DherancaSuperSobrescrita;

// SUPERCLASSE: molde genérico de veículo
class VeiculoExemplo {

    String modeloVeiculo;
    int anoVeiculo;

    void exibirDetalhes() {
        System.out.println("Modelo: " + modeloVeiculo);
        System.out.println("Ano: " + anoVeiculo);
    }
}

// SUBCLASSE: herda de VeiculoExemplo com extends
class CarroExemplo extends VeiculoExemplo {

    int quantidadePortas;

    void exibirPortas() {
        System.out.println("Portas: " + quantidadePortas);
    }
}

public class ExemploHerancaBasica {

    public static void main(String[] args) {

        CarroExemplo carro = new CarroExemplo();

        // ATRIBUTOS HERDADOS: vieram da superclasse
        carro.modeloVeiculo = "Civic";
        carro.anoVeiculo = 2022;

        // ATRIBUTO PRÓPRIO: definido na subclasse
        carro.quantidadePortas = 4;

        // MÉTODOS HERDADOS E PRÓPRIOS
        carro.exibirDetalhes();  // método da superclasse
        carro.exibirPortas();    // método da subclasse
    }
}