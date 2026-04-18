import java.util.HashSet;

public class SetMethods {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        //1. Add elements to set
        set.add(10);
        set.add(20);
        set.add(8);
        System.out.println(set);
        //2. Add All methods
        HashSet<Integer> set2 = new HashSet<>();
        set2.add(9);
        set2.add(8);
        set2.add(10);//ignored
        set.addAll(set2);
        System.out.println(set);


       /* //3. Remove
       set.remove(8);
        System.out.println(set);

        //4.removeAll()
        set.removeAll(set2);
        System.out.println(set);*/

        //5.retainAll()
        set.retainAll(set2);
        System.out.println(set2);

        //6. contains
        System.out.println(set.contains(10));

        //7. size()
        System.out.println(set.size());

        //8.isEmpty()
        System.out.println(set.isEmpty());
        /*   //9. clear()
        set.clear();
        System.out.println(set);
         */
        //10. Iterate set
        for(Integer num : set){
            System.out.println(num);
        }
        //11. toArray()
        Object[] arr = set.toArray();

        //12. equals()
        System.out.println(set.equals(set2));
    }
}
