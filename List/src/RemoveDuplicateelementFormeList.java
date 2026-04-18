import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class RemoveDuplicateelementFormeList{
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,2,3,3,4,4);
        HashSet<Integer> hs = new HashSet<>();
        for(Integer num : list){
            hs.add(num);
        }
        System.out.println(hs);

        //second way
        HashSet<Integer> set= new HashSet<>(list);
        System.out.println(set);

    }
}