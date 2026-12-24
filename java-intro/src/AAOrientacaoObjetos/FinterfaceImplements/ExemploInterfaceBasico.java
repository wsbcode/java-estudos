package AAOrientacaoObjetos.FinterfaceImplements;


// INTERFACE: contrato que define o método voar()
interface VoadorExemplo {
    void voar();
}

// CLASSE: assina o contrato e implementa o método
class AviaoExemplo implements VoadorExemplo {

    @Override
    public void voar() {
        System.out.println("Avião voando com motores");
    }
}

public class ExemploInterfaceBasico {

    public static void main(String[] args) {

        // OBJETO: criado a partir da classe que implementa a interface
        AviaoExemplo aviao = new AviaoExemplo();
        aviao.voar(); // Avião voando com motores
    }
}