import java.util.ArrayList;
import java.util.Arrays;

public class FindSumOfElement {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(10,20,30,40,50));
        int sum = 0;
        for(Integer num : al){
            sum = sum + num;
        }
        System.out.println(sum);
    }
}
