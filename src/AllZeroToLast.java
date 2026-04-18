import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class AllZeroToLast {
    public static void main(String[] args){
        Integer[] arr = {1,2,0,3,0,4};
        int count =0;
        List<Integer> list = new ArrayList<Integer>(Arrays.asList(arr));
        List<Integer> result = new ArrayList<Integer>();

        for(int num : list){
           if(num !=0){
               result.addLast(num);
           }

        }
        for( int num : list){
            if(num == 0){
                result.add(num);
            }
        }
        System.out.print(result);
    }
}
