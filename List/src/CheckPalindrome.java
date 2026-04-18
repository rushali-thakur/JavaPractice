import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

public class CheckPalindrome {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1, 2, 1));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(1, 2, 1));
        Collections.reverse(list);
        LinkedList<Integer> reversed = list;
        if(list.equals(list2)){
            System.out.println("it is palindrome::"+list);
        }




        }
    }
