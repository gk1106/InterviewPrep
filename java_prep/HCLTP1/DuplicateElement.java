package java_prep.HCLTP1;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class DuplicateElement {
    public static void main(String[] args) {
        int[] numbers={21,22,34,12,21,66,77,12,9,43,22,34};

        Set<Integer> set=new TreeSet<>();
//        for(int num:numbers){
//            if(!nonduplicate.add(num)){
//               System.out.println(num);
//
//            }
//
//        }

//       List<Integer> result= numbers.stream()
//               .filter(n -> !set.add(n)).distinct()
//               .toList();
//       System.out.println(result);

        Arrays.stream(numbers)
                .filter(n -> !set.add(n))
                .distinct()
                .forEach(System.out::println);

    }
}
