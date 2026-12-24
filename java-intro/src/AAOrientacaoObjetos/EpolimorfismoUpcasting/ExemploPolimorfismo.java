package AAOrientacaoObjetos.EpolimorfismoUpcasting;


class AnimalExemplo {
    void emitirSom() {
        System.out.println("Som genérico de animal");
    }
}

class GatoExemplo extends AnimalExemplo {
    @Override
    void emitirSom() {
        System.out.println("Miau");
    }
}

class CachorroExemplo extends AnimalExemplo {
    @Override
    void emitirSom() {
        System.out.println("Au au");
    }
}

public class ExemploPolimorfismo {
    public static void main(String[] args) {

        // UPCASTING + POLIMORFISMO
        AnimalExemplo animal1 = new GatoExemplo();
        AnimalExemplo animal2 = new CachorroExemplo();

        // O método chamado depende do OBJETO real, não do tipo da variável
        animal1.emitirSom(); // Miau
        animal2.emitirSom(); // Au au
    }
}