import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class CheckIfListHaveCommonElement {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1,2,3,4,5));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(5,7,8,9,10));

        list.retainAll(list2);
        if(list.isEmpty()){
            System.out.println("list does not have common element:" );
        }
        else{
            System.out.println("list  have common element:" );
        }

    }
}
