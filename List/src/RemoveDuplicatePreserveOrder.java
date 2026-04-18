import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;

public class RemoveDuplicatePreserveOrder{
    public static void main(String[] args){
        List<Integer> list = new LinkedList<>(Arrays.asList(1,2,3,2,4,5,3,6,7));
        LinkedHashSet<Integer> linkedSet = new LinkedHashSet<>(list);
        System.out.println(linkedSet);
    }
}