import java.util.Arrays;
import java.util.LinkedList;

public class FindMiddleElement {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1,2,3,4,5));
        int middleNum = list.size()/2;
        System.out.println(list.get(middleNum));
    }
}
