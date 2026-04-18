import java.util.HashMap;
import java.util.Map;

public class CountNumberOfWordsInGivenString {
    public static void main(String[] args){
        String str[] = {"rushali","rushikesh","rushali","bhadoria"};
        HashMap<String,Integer> map = new HashMap<>();
        for(String word : str){
        map.put(word,map.getOrDefault(word,0) +1);
        }
        System.out.println(map);
        for(Map.Entry<String,Integer> e : map.entrySet()){
            if(e.getValue()>1){
                System.out.println("duplicate number is : " +  e.getKey());
            }
        }
    }
}
