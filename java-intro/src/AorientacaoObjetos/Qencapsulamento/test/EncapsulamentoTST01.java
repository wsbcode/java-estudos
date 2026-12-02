package AorientacaoObjetos.Qencapsulamento.test;

// Importa a classe Encapsulamento que está em outro pacote (AorientacaoObjetos.Qencapsulamento.main)

import AorientacaoObjetos.Qencapsulamento.main.Encapsulamento;

public class EncapsulamentoTST01 {
    public static void main(String[] args) {
        // Cria um objeto usando o construtor que recebe nome e cpf; 'saldo' começa com o padrão 0.0
        Encapsulamento dados = new Encapsulamento("William", "123456789");

        // Como 'cpf' e 'nome' são 'public', podem ser alterados diretamente por fora da classe
        dados.cpf = "9999999999";
        dados.nome = "William Barbosa";
        // Como 'saldo' é 'private', não dá para fazer 'dados.saldo = 100'; usa-se o método 'setSaldo'
        dados.setSaldo(100);

        // Imprime os valores atuais de 'cpf', 'nome' e 'saldo' (lido via 'getSaldo')
        System.out.println(dados.cpf);
        System.out.println(dados.nome);
        System.out.println(dados.getSaldo());
    }
}