import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteration {
    public static void main(String[] args){
        ArrayList al = new ArrayList();
        al.add(1);
        al.add(2);
        al.add(3);
        al.add(4);

        //first way to iterate - using for loop
        for(int i=0; i<al.size(); i++){
            System.out.println(al.get(i));
        }
        //second way to iterate - using for each loop
        for(Object o : al){
            System.out.println(o);
        }
        //third way to iterate - using while loop
        int i = 0;
        while(i<al.size()){
            System.out.println(al.get(i));
            i++;
    }
        //fourth way to iterate - for each loop
        al.forEach(e -> System.out.println(e));

        //fifth way to iterate - using iterator
        Iterator itr= al.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
}}
