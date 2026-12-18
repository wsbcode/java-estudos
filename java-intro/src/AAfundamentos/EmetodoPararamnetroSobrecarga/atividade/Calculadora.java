package AAfundamentos.EmetodoPararamnetroSobrecarga.atividade;

public class Calculadora {
    // SOBRECARGA: soma dois números
    static int somar(int primeiroNumero, int segundoNumero) {
        return primeiroNumero + segundoNumero;
    }

    // SOBRECARGA: soma três números
    static int somar(int primeiroNumero, int segundoNumero, int terceiroNumero) {
        return primeiroNumero + segundoNumero + terceiroNumero;
    }

    // RETORNO DOUBLE: média de dois números (divisão com precisão)
    static double calcularMedia(double primeiraNota, double segundaNota) {
        return (primeiraNota + segundaNota) / 2;
    }

    public static void main(String[] args) {

        // CHAMADA com 2 parâmetros
        System.out.println("Soma de 2: " + somar(10, 5));        // 15

        // CHAMADA com 3 parâmetros
        System.out.println("Soma de 3: " + somar(10, 5, 3));     // 18

        // CHAMADA com retorno double
        System.out.println("Média: " + calcularMedia(7.5, 8.5)); // 8.0
    }
}
