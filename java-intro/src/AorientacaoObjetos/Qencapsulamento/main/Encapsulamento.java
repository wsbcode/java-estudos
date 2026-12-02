package AorientacaoObjetos.Qencapsulamento.main;

public class Encapsulamento {
    // Atributos públicos: podem ser acessados e alterados diretamente de fora da classe
    public String nome;
    public String cpf;
    // Atributo privado: só pode ser acessado diretamente dentro desta própria classe Encapsulamento
    private double saldo;

    // Construtor padrão (sem parâmetros): cria o objeto já definindo saldo inicial igual a 0.0
    public Encapsulamento() {
        this.saldo = 0.0;
    }

    // Construtor com nome e cpf: inicializa esses dois atributos (saldo fica com o valor padrão 0.0)
    public Encapsulamento(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    // Getter: método público para ler o valor de 'saldo' de fora da classe
    public double getSaldo() {
        return saldo;
    }

    // Setter: método público para alterar o valor de 'saldo' de fora da classe
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}