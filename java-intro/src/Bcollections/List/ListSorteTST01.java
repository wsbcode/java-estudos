package Bcollections.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListSorteTST01 {
    public static void main(String[] args) {
        List<String> animes = new ArrayList<>();
        animes.add("Dragon ball Z");
        animes.add("Solo leveling");
        animes.add("Attack on titan");
        animes.add("Demon Slayer");
        animes.add("Black Clover");

        Collections.sort(animes);

        for (String anime : animes) {
            System.out.println(anime);
        }

    }
}
