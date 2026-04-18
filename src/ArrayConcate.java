import java.util.Arrays;
import java.util.stream.Stream;

public class ArrayConcate {
    public static void main(String[] args){
        String[] str1 = {"rushali","rushikesh","rushi"};
        String[] str2 = {"dinki", "bhadoria","belona"};

        Stream<String> a =Arrays.stream(str1);
        Stream<String> b = Arrays.stream(str2);

       String[] concatedArray = Stream.concat(a,b).toArray(String[]::new);
       for(String s : concatedArray){
           System.out.println(s);
       }

    }

}
