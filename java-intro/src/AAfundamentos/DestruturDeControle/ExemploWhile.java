package AAfundamentos.DestruturDeControle;

public class ExemploWhile {

    public static void main(String[] args) {

        // WHILE: repete enquanto a condição for verdadeira
        // Use quando NÃO sabe quantas vezes vai repetir
        int tentativasRestantes = 3;

        while (tentativasRestantes > 0) {
            System.out.println("Tentativas restantes: " + tentativasRestantes);
            tentativasRestantes--;   // diminui 1 a cada volta
        }
    }
}
