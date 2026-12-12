package java_prep.HCLTP1;

public class StringCompress {
    public static void main(String[] args) {

        String str="aabbcccddaaaabcccc";

        StringBuilder sb=new StringBuilder();


        int count=1;
        char firstLet=str.charAt(0);

        for(int i=1;i<str.length();i++){

            if(str.charAt(i) == firstLet){
                count++;
            }else{
                sb.append(firstLet).append(count);
                firstLet=str.charAt(i);
                count=1;
            }

        }
        sb.append(firstLet).append(count);

System.out.println(sb);
    }

}
