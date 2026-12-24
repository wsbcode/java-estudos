// INTERFACE: contrato com o método imprimir()
interface ImprimivelExemplo1 {
    void imprimir();
}

// CLASSE 1: implementa o contrato com o texto do documento
class DocumentoExemplo implements ImprimivelExemplo1 {
    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento");
    }
}

// CLASSE 2: implementa o contrato com o texto da foto
class FotoExemplo implements ImprimivelExemplo1 {
    @Override
    public void imprimir() {
        System.out.println("Imprimindo foto");
    }
}

public class ImprimivelExemplo {
    public static void main(String[] args) {

        // UPCASTING: variável do tipo interface recebe objeto da classe
        ImprimivelExemplo1 exemplo = new DocumentoExemplo();
        ImprimivelExemplo1 exemplo2 = new FotoExemplo();

        // POLIMORFISMO: cada objeto executa sua própria versão
        exemplo.imprimir();   // Imprimindo documento
        exemplo2.imprimir();  // Imprimindo foto
    }
}