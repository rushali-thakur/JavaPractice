import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;

public class Treemap {
    public static void main(String[] args){
        TreeMap  treeMap = new TreeMap();
        treeMap.put(80,"rushali");
        treeMap.put(60,"rushikesh");
        treeMap.put(90,"anmol");
        treeMap.put(50,"prakash");

        System.out.println(treeMap);
       /* Set set = treeMap.entrySet();
        System.out.println(set);

        Iterator itr = set.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }*/
        System.out.println(treeMap.ceilingEntry(70));

    }
}
