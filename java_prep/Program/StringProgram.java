package java_prep.Program;

public class StringProgram {
    public static void main(String[] args) {

        try {
            String name="name1 i2s  gan3esh m0y";

            String[] words=name.split("\\s+");



            String[] result=new String[words.length];



            for(String res:words){

                String word=res.replaceAll("[^a-zA-Z]","");
                int index=Integer.parseInt(res.replaceAll("[^0-9]",""));

                result[index]=word;


            }
            String finalString=String.join(" ",result);

            System.out.print(finalString);
        }catch (NullPointerException ne) {
            System.out.println("NPE in the word Kinldy check");
        }


    }
}


