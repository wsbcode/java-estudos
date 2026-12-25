package AAOrientacaoObjetos.LdiferencaEqualEigualIgual;



public class ExemploLiteral {

    public static void main(String[] args) {

        // LITERAIS: o Java reaproveita o mesmo objeto no pool de strings
        String nome1 = "Ana";
        String nome2 = "Ana";

        // == : mesmo objeto no pool → true
        System.out.println("== : " + (nome1 == nome2));        // true

        // EQUALS: mesmo texto → true
        System.out.println("equals: " + nome1.equals(nome2));  // true
    }
}