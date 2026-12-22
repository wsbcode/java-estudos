package AAOrientacaoObjetos.AclassesObjetoContrutores;

// CLASSE: molde de um veículo
class VeiculoExemplo {

    String modeloVeiculo;
    int anoVeiculo;

    // CONSTRUTOR: parâmetros com o MESMO nome dos atributos
    VeiculoExemplo(String modeloVeiculo, int anoVeiculo) {
        // THIS: diferencia o atributo do parâmetro
        // this.modeloVeiculo = atributo do objeto
        // modeloVeiculo = parâmetro recebido
        this.modeloVeiculo = modeloVeiculo;
        this.anoVeiculo = anoVeiculo;
    }
}

public class ExemploThis {

    public static void main(String[] args) {

        VeiculoExemplo veiculo = new VeiculoExemplo("Civic", 2022);

        System.out.println("Modelo: " + veiculo.modeloVeiculo); // Civic
        System.out.println("Ano: " + veiculo.anoVeiculo);       // 2022
    }
}