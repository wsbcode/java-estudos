package AAOrientacaoObjetos.LdiferencaEqualEigualIgual.atividade;

import java.util.Objects;

class Usuario {

    String loginUsuario;

    Usuario(String loginUsuario) {
        this.loginUsuario = loginUsuario;
    }

    // EQUALS: compara o conteúdo do login
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Usuario outro = (Usuario) o;
        return Objects.equals(loginUsuario, outro.loginUsuario);
    }

    // HASHCODE: usa o mesmo campo do equals
    @Override
    public int hashCode() {
        return Objects.hash(loginUsuario);
    }
}

public class UsuarioExemplo {

    public static void main(String[] args) {

        // DOIS OBJETOS DIFERENTES COM O MESMO LOGIN
        Usuario usuario1 = new Usuario("ana");
        Usuario usuario2 = new Usuario("ana");

        // == COMPARA REFERÊNCIA: objetos diferentes na memória → false
        System.out.println("== : " + (usuario1 == usuario2));        // false

        // EQUALS COMPARA CONTEÚDO: mesmo login → true
        System.out.println("equals: " + usuario1.equals(usuario2));  // true
    }
}