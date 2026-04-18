import java.util.HashMap;
import java.util.Map;

public class AnagramString {
    public static void main(String[] args) {
        String s1 = "listen";
        char arr1[] = s1.toCharArray();
        String s2 = "silent";
        char arr2[] = s2.toCharArray();
        Map<Character, Integer> map1 = new HashMap<>();
        boolean isAnagram  = false;

        for (Character ch : arr1) {
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }


        for (Character ch : arr2) {
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map1);

        for (int val : map1.values()){
            if(val != 0){
                isAnagram=true;
                break;
            }
        }
        System.out.println("it is anagram :" +isAnagram);
    }
}