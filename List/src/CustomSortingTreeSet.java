import java.util.Collections;
import java.util.TreeSet;

public class CustomSortingTreeSet {
    public static void main(String[] args){
        TreeSet<Integer> treeSet = new TreeSet<>(Collections.reverseOrder());
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        treeSet.add(80);
        treeSet.add(50);

        System.out.println(treeSet);


    }
}
