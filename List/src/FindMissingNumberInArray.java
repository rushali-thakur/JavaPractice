import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class FindMissingNumberInArray {
    public static void main(String[] args){
       int[] list = {1,2,4,6};
        HashSet<Integer> hashSet = new HashSet<>();
        int num1 =6;
        for(Integer num : list){
            hashSet.add(num);
        }
        for(int j=1; j<=num1; j++) {
            if (!hashSet.contains(j)) {
                {
                    System.out.println("this is the missing no:" + j);
                }
            }
        }}
}
