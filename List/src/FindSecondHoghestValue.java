import java.util.*;

public class FindSecondHoghestValue {
    public static void main(String[] args) {
        //String[] str = {"aa", "aa", "aa", "bb", "bb", "cc", "dd"};
        HashMap<String, Integer> map = new HashMap<>();
        LinkedList<Integer> list = new LinkedList<>();
        map.put("a", 20);
        map.put("b", 10);
        map.put("c", 40);
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            int val = e.getValue();
            list.add(val);
        }
        Collections.sort(list);
        Collections.reverse(list);
        for (Map.Entry<String, Integer> e1 : map.entrySet()) {
            if (e1.getValue().equals(list.get(1))) {
                System.out.println("second largest no :" + e1.getKey());
            }
        }
    }
}
