import java.security.Key;
import java.util.*;

public class FindFirstDuplicate {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 2, 5, 6, 7));
        HashSet<Integer> set = new HashSet<>();
       // HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (int i = 0; i <= list.size() - 1; i++) {
            for(int j=i+1; j<list.size()-1; j++ ){
                if(list.get(i)==list.get(j)){
                    set.add(list.get(i));
                    break;
                }
            }
        }
        System.out.println(set);
    }
}