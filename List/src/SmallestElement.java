import java.util.ArrayList;
import java.util.Arrays;

public class SmallestElement {
    public static void main(String[] args){

        ArrayList<Integer> al = new ArrayList<Integer>(Arrays.asList(120,20,30,40));
        int smallestNum = al.get(0);
        for(Integer num : al){
            if(num < smallestNum){
                smallestNum = num;
            }
        }
        System.out.println("smallest num : " + smallestNum);
    }
}
