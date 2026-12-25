package java_prep.InterviewPrepare;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class CountAword {
    public static void main(String[] args) {

        String name="programming";

        Map<Character,Integer> map= new TreeMap<>();

        for(Character let:name.toCharArray()){


            map.put(let,map.getOrDefault(let,0)+1);
        }

        System.out.println(map);

    }

}
