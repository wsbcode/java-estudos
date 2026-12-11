package Bcollections.varied;

import Bcollections.equals.domin.Animes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BinarySearchTST02 {
    public static void main(String[] args) {
        List<Animes> animes = new ArrayList<>(6);
        animes.add(new Animes(4L, "Attack on titan", 17.88));
        animes.add(new Animes(2L, "Solo leveling", 200.0));
        animes.add(new Animes(5L, "Demon Slayer", 22.22));
        animes.add(new Animes(1L, "Dragon ball Z", 19.0));
        animes.add(new Animes(3L, "Black Clover", 34.45));

        for (Animes anime : animes) {
            System.out.println(anime.toString());
        }
        System.out.println("-----------");

        Collections.sort(animes);

        for (Animes anime : animes) {
            System.out.println(anime.toString());
        }
    }

}
