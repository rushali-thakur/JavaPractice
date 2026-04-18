import java.util.HashMap;
import java.util.Map;

public class MapMethods {
    public static void main(String[] args){
        HashMap<Integer,String> map = new HashMap<>();
        //1. Add data
        map.put(1,"java");
        map.put(2,"python");
        map.put(3,"ruby");

        //2. update
        map.put(1,"python");
        System.out.println(map);

        //3. get()
        System.out.println(map.get(1));

        //4. getOrDefault()
        System.out.println(map.getOrDefault(2,"not found"));

        //5.containsKey()
        System.out.println(map.containsKey(1));

        //6. containsValue()
        System.out.println(map.containsValue("python"));

        //7. Remove()
        System.out.println(map.remove(1));
        System.out.println(map);
        map.remove(2,"python");
        System.out.println(map);

        //8. replace()-key, value
        map.replace(3,"java");
        System.out.println(map);

        //9. replace()- by value of new and old
        map.replace(3,"java","php");
        System.out.println(map);

        //10. putIfAbsent
        map.putIfAbsent(1,"pearl");
        map.putIfAbsent(2,"java");
        System.out.println(map);

        //11. size()
        System.out.println(map.size());

        //12. isEmpty()
        System.out.println(map.isEmpty());

        /* //13. clear()
        map.clear();
        */

        //14.keySet()
        System.out.println(map.keySet());

        //15. values
        System.out.println(map.values());

        //16. entrySet
        for(Map.Entry<Integer,String>entry : map.entrySet()) {
            System.out.println(entry.getKey() +":"+ entry.getValue());
        }

        //17. forEach()
        map.forEach((k,v)-> System.out.println(k + ":" + v));

        //18. compute() it can increase value by plus
        System.out.println(map.compute(2,(k,v) -> v +" final"));

        //19. merge()
        System.out.println(map.merge(1,"language",(oldVal,newVal) -> oldVal + " " + newVal));

    }
}
