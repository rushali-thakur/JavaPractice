import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ListExample {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<Integer>();
        //1.add element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);

        //2. get element
        System.out.println(list.get(1));

        //3. add element at specific index
        list.add(1,10);
        System.out.println(list);

        //4.update element:set
        list.set(2,20);
        System.out.println(list);

        //5.Remove element
        list.remove(3);
        System.out.println(list);

        //6. remove element by value
        list.remove(Integer.valueOf(4));
        System.out.println(list);

        // 7. size
        System.out.println(list.size());

        // 8. check element that it is contains given element or not -- return boolean value
        System.out.println(list.contains(10));

        //9. check empty or not
        System.out.println(list.isEmpty());

        // 10. clear list
       /*list.clear();
        System.out.println(list);*/

       /* // 11. Iterate List (1)
        Iterator itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }*/
        //(2) for each loop
        for(Integer num : list){
            System.out.println(num);
        }
        //(3) for loop
      /*  for(int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }*/

        list.add(50);
        list.set(0,30);
        System.out.println(list);

        //12. sorting order
        Collections.sort(list);
        System.out.println(list);

        //13. reverse
       Collections.reverse(list);
        System.out.println(list);

        // 14. convert to array
        Object[] arr = list.toArray();

        // 15. add all
        List<Integer> list2 = new ArrayList<Integer>();
        list2.add(10);
        list.addAll(list2);
        System.out.println(list);

        // 16. remove all
       /* list.removeAll(list2);
        System.out.println(list);*/

        //17. retain common element
        /*list.retainAll(list2);
        System.out.println(list);*/

        //18. index of
        System.out.println(list.indexOf(10));

        //19.last index of
        System.out.println(list.lastIndexOf(30));


    }
}
