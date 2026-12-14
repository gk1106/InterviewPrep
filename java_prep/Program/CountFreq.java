package java_prep.Program;

import java.util.HashMap;

public class CountFreq {
    public static void main(String[] args) {
//count freq program
        String[] values = {"ball", "bat", "ball", "gun", "pipe"};

        HashMap<String,Integer> word=new HashMap<>();

        for(String res:values){


                word.put(res,word.getOrDefault(res,0)+1);



        }

        System.out.println(word.entrySet());

    }

}
