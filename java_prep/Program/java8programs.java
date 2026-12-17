package java_prep.Program;

import java.util.Arrays;
import java.util.List;

public class java8programs {
    public static void main(String[] args) {


            List<Integer> numbers= Arrays.asList(20,32,43,11,2,3,67,78,90,212,231,333,90);


            //int sum=numbers.stream().reduce(0,Integer::sum);

//           double avg=numbers.stream()
//                           .mapToInt(Integer::intValue)
//                                   .average().orElse(0);

//        int max=numbers.stream()
//                        .max(Integer::compareTo)
//                                .get();

        int min=numbers.stream().min(Integer::compareTo).get().describeConstable().orElse(0);



            System.out.println(min);




    }
}
