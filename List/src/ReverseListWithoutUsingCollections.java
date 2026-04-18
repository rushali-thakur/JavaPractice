import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class ReverseListWithoutUsingCollections {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(10,20,30,40,50));
        for(int i=al.size()-1; i>= 0; i--){
            System.out.println(al.get(i));
        }
    }
}
