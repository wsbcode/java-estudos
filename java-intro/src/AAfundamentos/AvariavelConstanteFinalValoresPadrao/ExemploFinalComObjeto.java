package AAfundamentos.AvariavelConstanteFinalValoresPadrao;

import java.util.ArrayList;
import java.util.List;

public class ExemploFinalComObjeto {
    public static void main(String[] args) {
        // REFERÊNCIA FINAL: a variável aponta para ESTA lista e não pode
        // apontar para outra — aqui a referência é imutável
        final List<String> listaNomes = new ArrayList<>();

        // CONTEÚDO MUTÁVEL: o que é imutável é a referência, não o conteúdo
        // Por isso podemos adicionar itens normalmente
        listaNomes.add("Pedro");
        listaNomes.add("Maria");
        System.out.println(listaNomes);

        // listaNomes = new ArrayList<>();  // ❌ erro: a referência não pode mudar

    }
}
