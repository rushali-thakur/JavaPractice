import java.util.HashMap;

public class CountFrequencyOfCharacter {
    public static void main(String[] args){
        String str = "aabccd";
        char[] arr = str.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();
        for(Character ch : arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);
    }


}
