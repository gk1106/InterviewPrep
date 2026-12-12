package java_prep.HCLTP1;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class CountWord {
    public static void main(String[] args) {
        String name="leonielmessi";


        Map<Character,Long> result=name.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        n->n,
                        TreeMap::new,
                        Collectors.counting()

                ));

       // List<Map.Entry<Character,Long>>
        List<Character> finalRes= result.entrySet().stream()

                        .filter(n->n.getValue() > 1)
                .map(n->n.getKey())
                        .toList();


        System.out.println(finalRes);
    }

}
