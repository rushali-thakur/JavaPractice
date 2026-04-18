import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
    public static void main(String[] args){
        HashSet hs = new HashSet();
        hs.add(10);
        hs.add("rushali");
        hs.add(10.5);
        hs.add("enaminadika");
        hs.add("anmol");
        hs.add(10);

        System.out.println(hs);
        Iterator itr = hs.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
