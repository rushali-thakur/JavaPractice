import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FindSecondLargestNumber{
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(20,90,80,65,234));
        HashSet<Integer> set = new HashSet<>();
        int largestNumber = al.get(0);
        int secondLargestNumber = al.get(0);
        for(int i=1 ; i<= al.size()-1; i ++ ){
            int a = al.get(i);
            if(largestNumber<a){
                largestNumber = a;
        }
        }
        set.add(largestNumber);
        for(int j=1; j<=al.size()-1; j++){
            int b = al.get(j);
            if(set.contains(al.get(j))){
                continue;
            }
            if(secondLargestNumber < al.get(j)){
                secondLargestNumber = al.get(j);
            }
        }

        System.out.println("first largest number is : " + largestNumber);
        System.out.println("Second largest number is : " + secondLargestNumber);

}}