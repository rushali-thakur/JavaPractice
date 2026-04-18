import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class FindFrequencyOfEachElement {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(10, 10, 10, 20, 20, 30, 30, 40, 40, 40, 40));
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (Integer num : al) {
            if (hashMap.containsKey(num)) {
                hashMap.put(num, hashMap.get(num) + 1);
            } else {
                hashMap.put(num, 1);
            }
        }
        System.out.println(hashMap);
    }
}
