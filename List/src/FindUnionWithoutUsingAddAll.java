import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FindUnionWithoutUsingAddAll {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(4,5,6));
        HashSet<Integer> hashSet = new HashSet<>();
        for(Integer l : list ){
            hashSet.add(l);
        }
        for(Integer l2 : list2){
            hashSet.add(l2);
        }
        System.out.println(hashSet);

    }
}
