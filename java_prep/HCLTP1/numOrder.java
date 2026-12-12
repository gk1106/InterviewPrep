package java_prep.HCLTP1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class numOrder {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(0, 1, 0, 3, 12, 0, 5);

        List<Integer> result= Stream.concat(
                num.stream().filter(n->n!=0),
                num.stream().filter(n->n==0)
        ).toList();

        System.out.println(result);
    }
}
