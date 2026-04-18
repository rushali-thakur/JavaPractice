import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class CollectionListIterator {
    public static void main(String[] args){
        List l = new ArrayList();
        l.add("rushali");
        l.add("rushikesh");
        l.add("rushi");

       ListIterator lItr =  l.listIterator();
        while(lItr.hasNext()){
            System.out.println(lItr.next());
        }
        System.out.println("===================");

       while (lItr.hasPrevious()){
            System.out.println(lItr.previous());
        }
       //lItr.set(200);
       System.out.println(l);
        lItr.add(100);
        System.out.println(l);


    }
}
