package java_prep.Program;

import java.util.*;

public class javaCollection {
    public static void main(String[] args) {

        List<Integer>  numbers= Arrays.asList(21,32,45,67,77,33);


      Iterator<Integer> it= numbers.iterator();
      while(it.hasNext()){
          System.out.println(it.next());
      }

        Hashtable<Integer,String> names=new Hashtable<>();



    }
}
