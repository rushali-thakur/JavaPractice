import java.util.Map;
import java.util.stream.Collectors;

public class FindCharNo {
    public static void main(String[] args){
        String str = "rushali thakur";
      /* long count =  str.chars().filter(c -> (char) c == 'r' ).count();
        System.out.println(count);*/
        Map<Character,Long> map =  str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println(map);
    }
}
