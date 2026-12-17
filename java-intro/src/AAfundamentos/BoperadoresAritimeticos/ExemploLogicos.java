package AAfundamentos.BoperadoresAritimeticos;

public class ExemploLogicos {

    public static void main(String[] args) {

        boolean temIdade = true;
        boolean temDocumento = false;

        // E (&&): precisa dos DOIS verdadeiros para dar true
        boolean podeEntrar = temIdade && temDocumento;
        System.out.println("Pode entrar: " + podeEntrar); // false

        // OU (||): basta UM verdadeiro para dar true
        boolean podeTentar = temIdade || temDocumento;
        System.out.println("Pode tentar: " + podeTentar); // true

        // NÃO (!): inverte o valor booleano
        boolean semDocumento = !temDocumento;
        System.out.println("Sem documento: " + semDocumento); // true
    }
}