import java.util.Arrays;
import java.util.LinkedList;

public class MergeTwoLinkedList {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1, 2, 1));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(1, 2, 1));
        list.addAll(list2);
        System.out.println(list);
        //remove specificelement
        list.remove(Integer.valueOf(2));
        System.out.println(list);

    }
}
