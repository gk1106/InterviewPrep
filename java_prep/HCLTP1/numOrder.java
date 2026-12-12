package java_prep.HCLTP1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class numOrder {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(0, 1, 0, 3, 12, 0, 5);

//List<Integer> result= Stream.concat(
//       nums.stream().filter(n->n !=0 ),
//        nums.stream().filter(n->n==0)
//).toList();

        //method 2
List<Integer> result=new ArrayList<>();

        int ZeroCount=0;

        for(Integer num: nums){

            if(num != 0){
                result.add(num);

            }else{
                ZeroCount++;
            }
        }

        for(int i=0;i<ZeroCount;i++){
            result.add(0);

        }

        System.out.println(result);
    }
}
