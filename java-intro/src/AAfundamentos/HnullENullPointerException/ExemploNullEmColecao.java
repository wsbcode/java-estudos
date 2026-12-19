package AAfundamentos.HnullENullPointerException;

public class ExemploNullEmColecao {
    public static void main(String[] args) {

        // ARRAY: elementos não inicializados recebem null
        String[] listaNomes = new String[3];
        System.out.println(listaNomes[0]); // null

        // LISTA: referência sem inicialização é null
        // List<String> listaNomes = null;
        // listaNomes.add("Ana"); // ❌ NPE — lista é null

        // LISTA CORRETA: inicializada com new ArrayList
        java.util.List<String> listaNomes2 = new java.util.ArrayList<>();
        listaNomes2.add("Ana"); // ✅ funciona
        System.out.println(listaNomes2); // [Ana]
    }
}
