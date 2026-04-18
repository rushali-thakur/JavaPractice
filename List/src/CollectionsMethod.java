import java.util.ArrayList;
import java.util.Collections;

public class CollectionsMethod {
    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();

        list.add("grapes");
        list.add("orange");
        list.add("banana");
        list.add("apple");
        list.add("apple");
        list.add("strawberry");

        //1. sorting()
        Collections.sort(list);
        System.out.println(list);

        //2. binarySearch()
        int index = Collections.binarySearch(list,"orange");
        System.out.println("orange at index :" + index);

        //3. reverseOrder()
        Collections.reverse(list);
        System.out.println(list);

        //4.Iteration
        var itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        //5. max() and min()
        System.out.println(Collections.max(list));
        System.out.println(Collections.min(list));

        //6.shuffle()
        Collections.shuffle(list);
        System.out.println(list);

        //7. frequency
        int count = Collections.frequency(list,"apple");
        System.out.println("apple : " + count + " times");

        //8. swap() two elements
        Collections.swap(list,1,2);
        System.out.println(list);


    }
}
