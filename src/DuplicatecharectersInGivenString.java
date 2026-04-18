import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DuplicatecharectersInGivenString {
    public static void main(String[] args) {
       /* String str = "i abaai";
        Set<Character> set = new HashSet<Character>();
        for (int i = 0; i < str.length(); i++) {
            char a=str.charAt(i);
            int count = 1;
            if (set.contains(str.charAt(i))) {
                continue;
            }
            for (int j = i + 1; j < str.length(); j++) {
                char b=str.charAt(j);
                if (str.charAt(i) == str.charAt(j)) {
                    if (str.charAt(i) == ' ') {
                        continue;
                    }
                    if (set.add(str.charAt(i))) {
                        System.out.println("duplicate word is : " + str.charAt(j));
                    }
                    count++;

                }
            }
            if (!(count == 1)) {
                System.out.println(count);
            }
        }*/
        String str = "java";
        char[] arr = str.toCharArray();
        HashMap<Character,Integer> hashMap = new HashMap<>();
        for(Character ch : arr){
            if(hashMap.containsKey(ch)){
                    hashMap.put(ch,hashMap.get(ch)+1);
            }else {
                hashMap.put(ch,1);
            }
        }
        for(Map.Entry<Character,Integer> e : hashMap.entrySet()){
            if(e.getValue()>1){
                System.out.println(e.getKey() + " : " + e.getValue());
            }
        }
    }
}
