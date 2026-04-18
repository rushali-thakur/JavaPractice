import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class CheckListIsPalindrome {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(1,2,3,2,1));
        ArrayList<Integer>  al2 = new ArrayList<>(Arrays.asList(1,2,3,2,1));;
             Collections.reverse(al);

             if(al2.equals(al)){
                 System.out.println("it is palindrome" + al
                 );
             }
             else{
                 System.out.println("it is not a palindrome:" + al
                 );
             }

    }
}
