package java_prep.HCLTP1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindHighSal {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(21,43,202,55,12,32,45,78,90,101);

        Integer sechigh=numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0);

        System.out.println(sechigh);
    }
}
