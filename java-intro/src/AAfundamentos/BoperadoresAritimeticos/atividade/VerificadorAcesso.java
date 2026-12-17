package AAfundamentos.BoperadoresAritimeticos.atividade;

public class VerificadorAcesso {

    public static void main(String[] args) {

        int idadeCliente = 20;
        boolean temIngresso = true;
        boolean estaComDocumento = true;

        // RELACIONAL: maior de idade?
        boolean maiorDeIdade = idadeCliente >= 18;

        // LÓGICO: precisa ser maior E ter ingresso E estar com documento
        boolean podeEntrar = maiorDeIdade && temIngresso && estaComDocumento;

        System.out.println("Pode entrar: " + podeEntrar); // true

        // ARITMÉTICO: calcula quantos anos faltam para 18
        int anosQueFaltam = 18 - idadeCliente;
        System.out.println("Anos que faltam: " + anosQueFaltam); // -2 (já passou)
    }
}