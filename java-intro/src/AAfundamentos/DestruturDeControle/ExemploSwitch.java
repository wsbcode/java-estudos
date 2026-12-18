package AAfundamentos.DestruturDeControle;

public class ExemploSwitch {

    public static void main(String[] args) {

        int diaDaSemana = 3;

        // SWITCH: escolhe um caso com base no valor
        // O break impede que os casos seguintes também executem
        switch (diaDaSemana) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            case 3:
                System.out.println("Terça");
                break;
            default:
                System.out.println("Dia inválido");
                break;
        }
    }
}