import java.util.HashMap;
import java.util.Map;

public class FindDuplicateCharacter {
    public static void main(String[] args){
        String str = "aabbccdef";
        char[] arr = str.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();

      for(Character ch : arr){
           map.put(ch,map.getOrDefault(ch,0)+1);
       }
        System.out.println(map);

        for(Map.Entry<Character,Integer> e : map.entrySet()){
            //for first non repeated character
          /*  if(e.getValue()==1){
                System.out.println(e.getKey());
                break;
            }*/

            // uplicate no
            //for(Map.Entry<Character,Integer> e1 : map.entrySet()){
                if (e.getValue()>1){
                    System.out.println(e.getKey());
                }
            }
        }
        }
