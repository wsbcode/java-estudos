package Bcollections.List;

import java.util.ArrayList;
import java.util.List;

public class ListTSt01 {

    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>(16);

        nomes.add("Maria");
        nomes.add("Jose");
        nomes.add("Lucia");
        nomes.add("William");


        for (String nome : nomes) {
            System.out.println(nome);
        }
        nomes.remove("Lucia");
        nomes.remove(1);

        System.out.println("-----------");
        System.out.println(nomes);

        System.out.println("----------------");

        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(nomes.get(i));
        }

        List<Integer> numeros = new ArrayList<>();

        numeros.add(1);
        numeros.add(2);
        numeros.add(3);


        for (Integer numero : numeros) {
            System.out.println(numero);
        }




    }
}
