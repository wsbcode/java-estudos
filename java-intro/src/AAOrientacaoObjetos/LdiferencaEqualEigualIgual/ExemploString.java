package AAOrientacaoObjetos.LdiferencaEqualEigualIgual;



public class ExemploString {

    public static void main(String[] args) {

        // DUAS STRINGS COM MESMO TEXTO
        String nome1 = new String("Ana"); // cria objeto novo na memória
        String nome2 = new String("Ana"); // cria outro objeto novo

        // == COMPARA REFERÊNCIA: são objetos diferentes → false
        System.out.println("== : " + (nome1 == nome2));        // false

        // EQUALS COMPARA CONTEÚDO: mesmo texto → true
        System.out.println("equals: " + nome1.equals(nome2));  // true
    }
}