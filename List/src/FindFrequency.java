import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class FindFrequency {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1,2,3,1,2,3,1,1,1,2,2,3,4));
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        for(Integer list2 : list){
            if(hashMap.containsKey(list2)){
                hashMap.put(list2,hashMap.get(list2)+1);
            }else{
                hashMap.put(list2,1);
            }
        }
        System.out.println(hashMap);
    }
}
