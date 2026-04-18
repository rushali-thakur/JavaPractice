import java.util.Arrays;
import java.util.TreeSet;

public class SortElementAutomatically {
    public static void main(String[] args){
        TreeSet<Integer> treeSet = new TreeSet<>(Arrays.asList(30,40,10,20,40,20));
        System.out.println(treeSet);

        //find first
        System.out.println(treeSet.first());

        //find last
        System.out.println(treeSet.last());

        //Reverse order
        System.out.println(treeSet.descendingSet());
    }
}
