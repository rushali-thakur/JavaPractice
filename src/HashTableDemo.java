import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;

public class HashTableDemo {
    public static void main(String[] args){
        Hashtable ht = new Hashtable();
        ht.put(102,"rushali");
        ht.put(108,"rushali");
        ht.put(117,"rushali");
        ht.put(109,"rushali");
        ht.put(110,"rushali");
        System.out.println(ht);
        Set set = ht.entrySet();
        System.out.println(set);
        Iterator itr  = set.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }





    }
}
