import java.util.ArrayList;
import java.util.Arrays;

public class FindDifferenceBwTwoSets {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        list2.removeAll(list);
        System.out.println(list2);
    }
}
