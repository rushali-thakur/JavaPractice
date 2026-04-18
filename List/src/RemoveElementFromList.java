import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class RemoveElementFromList {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<> (Arrays.asList(23,23,4,523,45,6));
        list.remove(Integer.valueOf(23));
        System.out.println(list);

        //check list ciontains element

        System.out.println( list.contains(23));

        //convert list to array

        Object[] arr =  list.toArray();
        System.out.println(Arrays.toString(arr));

       Iterator<Integer> itr =  list.iterator();
       while(itr.hasNext()){
           System.out.println(itr.next());
       }
    }
}
