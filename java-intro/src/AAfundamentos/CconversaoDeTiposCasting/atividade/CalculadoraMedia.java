package AAfundamentos.CconversaoDeTiposCasting.atividade;

public class CalculadoraMedia {

    public static void main(String[] args) {

        // NOTAS COMO DOUBLE: guardam casas decimais
        double primeiraNota = 7.5;
        double segundaNota = 8.3;

        // SOMA: operação com double preserva a precisão
        double somaNotas = primeiraNota + segundaNota;

        // MÉDIA: divisão com double preserva a precisão
        double mediaComPrecisao = somaNotas / 2;
        System.out.println("Média com precisão: " + mediaComPrecisao); // 7.9

        // CASTING: descarta a parte decimal (trunca, não arredonda)
        int mediaTruncada = (int) mediaComPrecisao;
        System.out.println("Média truncada: " + mediaTruncada); // 7

        // ARREDONDAMENTO CORRETO: usa Math.round (não é cast)
        long mediaArredondada = Math.round(mediaComPrecisao);
        System.out.println("Média arredondada: " + mediaArredondada); // 8
    }
}