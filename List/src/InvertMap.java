import java.util.HashMap;
import java.util.Map;

public class InvertMap {
    public static void main(String[] args){
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"A");
        map.put(2,"B");

        Map<String,Integer> newMap = new HashMap<>();
        for(Map.Entry<Integer,String> e : map.entrySet()){
            newMap.put(e.getValue(),e.getKey());
        }
        System.out.println(newMap);
    }

}
