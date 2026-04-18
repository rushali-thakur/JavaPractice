import java.util.Iterator;
import java.util.TreeSet;

public class CollectionTreeSet {
    public static void main(String[] args){
        TreeSet ts = new TreeSet();
        ts.add(40);
        ts.add(60);
        ts.add(20);
        ts.add(50);
        ts.add(10);
//tree set can be used while we want our added data to be sorted
        Iterator itr = ts.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
