import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapDemo {
    public static void main(String[] args){
        HashMap<Integer,String > map = new HashMap();
        map.put(101,"rushali");
        map.put(102,"rushikesh");
        map.put(103,"dipak");
        map.put(103,"Anmol");
        map.put(104,null);

        for(Map.Entry mapEntry :map.entrySet()){
            System.out.println(mapEntry.getKey() + "->" +mapEntry.getValue());
        }



        //map.clear();
        //System.out.println(map.size());
        //System.out.println(map.containsKey(101));
        //System.out.println(map.containsValue("rushali"));
       // System.out.println(map);
        //System.out.println(map.remove(102));
        //System.out.println(map);
        //System.out.println(map.replace(103,"dipak","anmol"));
        /*System.out.println("map : " + map);
        Set set = map.entrySet();
        System.out.println(" Set : " + set);
        Iterator itr = set.iterator();
        while(itr.hasNext()){
            //System.out.println(itr.next());
            Map.Entry entry = (Map.Entry) itr.next();
            System.out.println(entry.getKey()+" -> "+entry.getValue());
        }*/

    }
}
