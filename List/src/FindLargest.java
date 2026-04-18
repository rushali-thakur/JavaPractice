import java.util.Arrays;
import java.util.LinkedList;

public class FindLargest {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(67, 89, 56, 90, 23));
        int largestNum = list.get(0);
        for (Integer list2 : list) {
            if (list2 > largestNum){
                largestNum = list2;
            }
        }
        System.out.println(largestNum);
    }
}
