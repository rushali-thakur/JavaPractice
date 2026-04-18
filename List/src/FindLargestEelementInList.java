import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindLargestEelementInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 50, 30, 60, 90);
        int largestNum = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            int primaryNum = list.get(i);
                if(primaryNum>largestNum){
                    largestNum=primaryNum;
                }
            }
        System.out.println("largest no : " +largestNum);
    }
}
