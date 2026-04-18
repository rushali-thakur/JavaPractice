import java.util.*;

public class StudentHoldingHighestMarks {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("rushali", 40);
        map.put("rushikesh", 70);
        map.put("rushi", 90);
        map.put("rishika", 80);


        LinkedList<Integer> list = new LinkedList<>(map.values());
        //Collections.sort(list);
        //Integer highestNo = list.lastIndexOf(map);
        System.out.println(list);
        Collections.sort(list);
        System.out.println(list);
        Integer highestNo = list.getLast();
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue().equals(highestNo)) {
                System.out.print(e.getKey() +"="+ e.getValue());
            }
        }
    }
}
