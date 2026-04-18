import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class AnagramString {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        System.out.println(arr1);
        System.out.println(arr2);
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("it is anagram");
        }
    }


}