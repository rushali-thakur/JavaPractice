import java.util.HashSet;

public class SetOperations {
    public static void main(String[] args){

        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(10);
        hashSet.add(20);
        HashSet<Integer> hashSet2 = new HashSet<>();
        hashSet2.add(10);
        hashSet2.add(20);
        hashSet2.add(30);
        //Union
       /* hashSet.addAll(hashSet2);
        System.out.println(hashSet);*/
        //Intersection
       hashSet.retainAll(hashSet2);
       System.out.println(hashSet);
    }
}
