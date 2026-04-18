import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class FindKeyWithMaximumValue
{
    public static void main(String[] args) {
        String str[] = {"bbbb", "cccc", "aaaa", "dddd", "bbbb", "aaaa","bbbb","bbbb"};
        Map<String, Integer> map = new HashMap<String, Integer>();
        for(String word : str){
            map.put(word,map.getOrDefault(word,0)+1);
        }
        System.out.println(map);
        int max = Integer.MIN_VALUE;
        String result = "";
        for(Map.Entry<String,Integer> e : map.entrySet()){
            if(e.getValue()>max){
                max = e.getValue();
                result= e.getKey();
            }
        }
        System.out.println(result);
    }
}