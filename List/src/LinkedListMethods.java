import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListMethods
{
    public static void main(String[] args){
        LinkedList<String> name = new LinkedList<String>();
        //1. add
        name.add("rushali");
        name.add("rushikesh");
        name.add("bhadoria");
        System.out.println(name);

        //2. addFirst() //3. add last()
        name.addFirst("dinki");
        name.addLast("rushi");
        System.out.println(name);

        //4. get() // 5. getFirst() //6. getLast()
        System.out.println(name.get(2));
        System.out.println(name.getFirst());
        System.out.println(name.getLast());

        //7. Remove, removeFirst, removeLast
        System.out.println(name.remove(0));

        //8. set()
        System.out.println(name.set(0,"dinki"));
        System.out.println(name);

        //9. contains()
        System.out.println(name.contains("rushali"));

        //10. size()
        System.out.println(name.size());

       /* //11. clear()
        name.clear();
        System.out.println(name);*/

        //12. indexOf()
        System.out.println(name.indexOf("rushikesh"));

        //13. Iterator()
        Iterator itr = name.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }



       /* // reverse linked list
        Collections.reverse(name);
        System.out.println(name);*/
    }
}
