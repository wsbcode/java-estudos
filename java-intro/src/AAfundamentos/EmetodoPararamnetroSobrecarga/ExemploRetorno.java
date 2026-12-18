package AAfundamentos.EmetodoPararamnetroSobrecarga;

public class ExemploRetorno {
    // MÉTODO: recebe dois números e RETORNA a soma
    // int = devolve um valor inteiro
    static int calcularSoma(int primeiroNumero, int segundoNumero) {
        int soma = primeiroNumero + segundoNumero;
        return soma;   // RETURN: devolve o valor e encerra o método
    }

    public static void main(String[] args) {

        // CHAMADA: o valor retornado é guardado em uma variável
        int resultado = calcularSoma(10, 5);
        System.out.println("Resultado: " + resultado); // 15

        // Também pode usar direto na expressão
        System.out.println("Dobro: " + (calcularSoma(10, 5) * 2)); // 30
    }
}
