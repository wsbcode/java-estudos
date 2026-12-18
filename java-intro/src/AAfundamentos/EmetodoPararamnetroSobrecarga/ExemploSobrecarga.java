package AAfundamentos.EmetodoPararamnetroSobrecarga;

public class ExemploSobrecarga {

    // SOBRECARGA 1: soma dois inteiros
    static int calcularSoma(int primeiroNumero, int segundoNumero) {
        return primeiroNumero + segundoNumero;
    }

    // SOBRECARGA 2: soma três inteiros
    // Mesmo nome, mas quantidade de parâmetros diferente
    static int calcularSoma(int primeiroNumero, int segundoNumero, int terceiroNumero) {
        return primeiroNumero + segundoNumero + terceiroNumero;
    }

    // SOBRECARGA 3: soma dois doubles
    // Mesmo nome e mesma quantidade, mas TIPO diferente
    static double calcularSoma(double primeiroNumero, double segundoNumero) {
        return primeiroNumero + segundoNumero;
    }

    public static void main(String[] args) {

        // O Java escolhe qual chamar com base nos ARGUMENTOS passados
        System.out.println(calcularSoma(10, 5));          // chama a 1 → 15
        System.out.println(calcularSoma(10, 5, 3));       // chama a 2 → 18
        System.out.println(calcularSoma(10.5, 5.5));      // chama a 3 → 16.0
    }
}
