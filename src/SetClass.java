import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetClass {
    public static void main(String[] args){
       Set s = new HashSet();
       s.add("rushikesh");
       s.add(27);
       s.add(100000);
       s.add("rushikesh");
       s.add(null);
       s.add(null);

      Iterator itr =  s.iterator();
      while(itr.hasNext()){
          System.out.println(itr.next());
      }

//set does not contains duplicate values and it is based on hashcode not on index
    }
}
