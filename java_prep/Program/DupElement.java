package java_prep.Program;

import java.util.*;
import java.util.stream.Collectors;

public class DupElement {
    public static void main(String[] args) {
    List<Integer> nums=List.of(1, 2, 3, 2, 4, 5, 1);


//  Map<Integer,Long> duplicateNumber=nums.stream()
//            .collect(Collectors.groupingBy(
//                    n->n,
//                    Collectors.counting()
//            ));
//
      List<Integer> result=duplicateNumber.entrySet().stream()
                      .filter(n->n.getValue()>1)
              .map(n->n.getKey())
                      .collect(Collectors.toList());

//        Set<Integer> set=new TreeSet<>();
//
//        List<Integer> result=nums.stream()
//                        .filter(n->!set.add(n))
//                                .collect(Collectors.toList());
  System.out.println(result);
    }
}
