package AAOrientacaoObjetos.HequalsHashCodetoString.atividade;

import java.util.Objects;

class Livro {
    String isbnLivro;
    String tituloLivro;

    Livro(String isbnLivro, String tituloLivro) {
        this.isbnLivro = isbnLivro;
        this.tituloLivro = tituloLivro;
    }

    @Override
    public String toString() {
        return "Livro{isbn='" + isbnLivro + "', titulo='" + tituloLivro + "'}";
    }

    // EQUALS: compara apenas o isbnLivro
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Livro livro = (Livro) o;
        return Objects.equals(isbnLivro, livro.isbnLivro);   // ✅ compara o isbn
    }

    // HASHCODE: usa apenas o isbnLivro (mesmo campo do equals)
    @Override
    public int hashCode() {
        return Objects.hash(isbnLivro);   // ✅ só o isbn
    }
}

public class LivroExemplo {
    public static void main(String[] args) {

        Livro livro1 = new Livro("001", "Livro 1");
        Livro livro2 = new Livro("001", "Livro 2");
        Livro livro3 = new Livro("002", "Livro 3");

        System.out.println(livro1);
        System.out.println(livro2);
        System.out.println(livro3);

        // TESTE DO EQUALS
        System.out.println("Livro1 == Livro2? " + livro1.equals(livro2)); // true (mesmo isbn)
        System.out.println("Livro1 == Livro3? " + livro1.equals(livro3)); // false (isbn diferente)
    }
}