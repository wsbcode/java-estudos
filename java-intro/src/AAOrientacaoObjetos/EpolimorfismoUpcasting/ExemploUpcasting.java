package AAOrientacaoObjetos.EpolimorfismoUpcasting;



class VeiculoExemplo {
    String modeloVeiculo;

    void mover() {
        System.out.println("Veículo se movendo");
    }
}

class CarroExemplo extends VeiculoExemplo {
    @Override
    void mover() {
        System.out.println("Carro andando nas rodas");
    }
}

public class ExemploUpcasting {
    public static void main(String[] args) {

        // UPCASTING: variável do tipo superclasse recebe objeto da subclasse
        VeiculoExemplo veiculo = new CarroExemplo();
        veiculo.modeloVeiculo = "Civic";

        // POLIMORFISMO: chama o método da SUBCLASSE, não da superclasse
        veiculo.mover(); // Carro andando nas rodas
    }
}