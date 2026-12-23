package AAOrientacaoObjetos.DherancaSuperSobrescrita;

// SUPERCLASSE: molde de animal
class AnimalExemplo {

    String nomeAnimal;

    // CONSTRUTOR DA SUPERCLASSE
    AnimalExemplo(String nomeAnimal) {
        this.nomeAnimal = nomeAnimal;
    }
}

// SUBCLASSE: herda de AnimalExemplo
class CachorroExemplo extends AnimalExemplo {

    String racaCachorro;

    // CONSTRUTOR DA SUBCLASSE
    CachorroExemplo(String nomeAnimal, String racaCachorro) {
        // SUPER: chama o construtor da superclasse
        // Precisa ser a PRIMEIRA instrução do construtor
        super(nomeAnimal);
        this.racaCachorro = racaCachorro;
    }
}

public class ExemploSuperConstrutor {

    public static void main(String[] args) {

        CachorroExemplo cachorro = new CachorroExemplo("Rex", "Labrador");

        System.out.println("Nome: " + cachorro.nomeAnimal);       // Rex
        System.out.println("Raça: " + cachorro.racaCachorro);     // Labrador
    }
}