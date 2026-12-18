package AAfundamentos.EmetodoPararamnetroSobrecarga;

public class ExemploParametros {
    // MÉTODO: recebe dois parâmetros e exibe a soma
    // void = não devolve nada
    static void exibirSoma(int primeiroNumero, int segundoNumero) {
        int soma = primeiroNumero + segundoNumero;
        System.out.println("Soma: " + soma);
    }

    public static void main(String[] args) {

        // CHAMADA: passa os argumentos 10 e 5 para os parâmetros
        exibirSoma(10, 5);   // Soma: 15
        exibirSoma(100, 20); // Soma: 120
    }
}
