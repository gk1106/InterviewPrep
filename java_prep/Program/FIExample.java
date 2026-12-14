package java_prep.Program;

import java.util.function.BiPredicate;

public class FIExample {
    public static void main(String[] args) {


        BiPredicate<Integer,String> validation=(age,country)-> age >= 18 && "INDIA".equals(country);

        boolean isEligible=validation.test(23,"INDIA");
        System.out.println(isEligible);




    }

}
