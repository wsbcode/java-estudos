package AAOrientacaoObjetos.GmodificadoresDeAcesso;


class AnimalExemplo {

    // PROTECTED: mesmo pacote + subclasses
    protected String nomeAnimal;

    // PACKAGE-PRIVATE (sem modificador): só mesmo pacote
    String habitatAnimal;

    public String getNome() {
        return nomeAnimal;
    }
}

class CachorroExemplo extends AnimalExemplo {

    void definirNome(String nome) {
        this.nomeAnimal = nome; // ✅ protected — é subclasse
    }
}

public class ExemploProtectedPackage {
    public static void main(String[] args) {
        CachorroExemplo cachorro = new CachorroExemplo();
        cachorro.definirNome("Rex");
        System.out.println(cachorro.getNome()); // Rex
    }
}