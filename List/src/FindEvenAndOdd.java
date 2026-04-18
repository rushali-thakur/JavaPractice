import java.util.ArrayList;
import java.util.Arrays;

public class FindEvenAndOdd {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(10,21,32,31,40,45));
        for(Integer num : al){
            if(num % 2 ==0 ){
                System.out.println("it is even mum : " + num);
            }else{
                System.out.println("it is odd num : " + num);
            }
        }
    }
}
