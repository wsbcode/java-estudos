package AAOrientacaoObjetos.FinterfaceImplements;



interface NadadorExemplo {
    void nadar();
}

interface CorredorExemplo {
    void correr();
}

// CLASSE: implementa VÁRIAS interfaces ao mesmo tempo
class TriatletaExemplo implements NadadorExemplo, CorredorExemplo {

    @Override
    public void nadar() {
        System.out.println("Nadando");
    }

    @Override
    public void correr() {
        System.out.println("Correndo");
    }
}

public class ExemploMultiplasInterfaces {

    public static void main(String[] args) {

        TriatletaExemplo atleta = new TriatletaExemplo();
        atleta.nadar();  // Nadando
        atleta.correr(); // Correndo
    }
}