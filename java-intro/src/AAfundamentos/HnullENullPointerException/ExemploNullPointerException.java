package AAfundamentos.HnullENullPointerException;

public class ExemploNullPointerException {
    public static void main(String[] args) {

        // VARIÁVEL NULL: não aponta para nenhum objeto
        String nomeCliente = null;

        // AQUI: tentar chamar um método em null causa NPE
        // System.out.println(nomeCliente.length()); // ❌ NullPointerException

        // USO SEGURO: verificar antes
        if (nomeCliente != null) {
            System.out.println("Tamanho: " + nomeCliente.length());
        } else {
            System.out.println("Nome é null — não dá pra usar");
        }

        // OUTRO USO SEGURO: atribuir um valor antes de usar
        nomeCliente = "Ana";
        System.out.println("Tamanho: " + nomeCliente.length()); // 3
    }
}
