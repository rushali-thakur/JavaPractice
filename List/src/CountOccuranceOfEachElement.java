import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class CountOccuranceOfEachElement {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 1, 2, 2, 3, 3, 4);
        int count = 1;
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i=0; i<= list.size()-1;i++){
            if(hashMap.containsKey(list.get(i))){
                hashMap.put(list.get(i), hashMap.get(list.get(i))+count );
            }else {
            hashMap.put(list.get(i),count);
        }}
        System.out.println(hashMap);

    }
}
