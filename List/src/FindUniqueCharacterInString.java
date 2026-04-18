import java.util.HashMap;

public class FindUniqueCharacterInString{
    public static void main(String[] args){
        String str = "aabbcde";
        char[] arr = str.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char key : map.keySet()){
            if(map.get(key)==1){
                System.out.println(key);
            }
        }
    }
}