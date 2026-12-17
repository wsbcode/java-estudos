package Bcollections.setHashSet.test;

import Bcollections.equals.domin.Animes;

import java.util.HashSet;
import java.util.Set;

public class SetTST01 {
    public static void main(String[] args) {
        Set<Animes> animes =  new HashSet<>();
        animes.add(new Animes(4L, "Attack on titan", 17.88));
        animes.add(new Animes(2L, "Solo leveling", 200.0));
        animes.add(new Animes(5L, "Demon Slayer", 22.22));
        animes.add(new Animes(1L, "Dragon ball Z", 19.0));
        animes.add(new Animes(3L, "Black Clover", 34.45));
        animes.add(new Animes(3L, "Black Clover", 34.45));

    for (Animes anime: animes) {
        System.out.println(anime);
    }


    }
}
