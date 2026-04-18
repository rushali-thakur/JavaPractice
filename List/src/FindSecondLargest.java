import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

public class FindSecondLargest {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(67,78,90,45,23,100,101));
        HashSet<Integer> hashSet = new HashSet<>();
        int largest = list.get(0);
        int secondLargest = list.get(0);
       for(int i=1; i<=list.size()-1; i++){
           if(list.get(i)>largest){
               largest = list.get(i);
           }
       }
       hashSet.add(largest);
       System.out.println(hashSet);
        for(int j=1; j<=list.size()-1; j++ ){
            if(hashSet.contains(list.get(j))){
                continue;
            }
            if(list.get(j)>secondLargest){
                secondLargest=list.get(j);
            }
        }
        System.out.println("Largest Number : " + largest);
        System.out.println("Second Largest Number : " + secondLargest);

    }
}
