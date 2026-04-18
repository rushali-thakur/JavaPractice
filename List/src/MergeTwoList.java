import java.util.ArrayList;
import java.util.Arrays;

public class MergeTwoList {
    public static void main(String[] args){
        ArrayList<Integer> al  = new ArrayList<>(Arrays.asList(10,20,30,40));
        ArrayList<Integer> al2  = new ArrayList<>(Arrays.asList(100,200,300,400));
        al.addAll(al2);
        System.out.println(al);

    }
}
