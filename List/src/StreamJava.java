import java.net.StandardSocketOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamJava {
    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,2);
        //1.filter()
        list.stream().filter(x -> x%2==0).forEach(System.out::println);
        //2.map()
        list.stream().map(x->x*2).forEach(System.out::println);
        //3.sorted()
        list.stream().sorted().forEach(System.out::println);
        //4.Distinct()-removes duplicate
        list.stream().distinct().forEach(System.out::println);
        //5.limit()
        list.stream().limit(3).forEach(System.out::println);
        //6.forEach()
        list.stream().forEach(x -> System.out.println(x));
        //7.collect() - to store in list,set or map
       // list.stream().filter(x -> x>2).toList();
        //8.count()
       // long count = list.size();
        //9.anyMatch() - match any one
        boolean result = list.stream().anyMatch(x -> x>3);
        System.out.println(result);
        //10.AllMatch()
       boolean resu =  list.stream().allMatch(x -> x>0);
        System.out.println(resu);
        //11. noneMatch()
        boolean re  = list.stream().noneMatch(x -> x<0);
        System.out.println(re);
        //12.findFirst()
       Optional<Integer> optional =  list.stream().findFirst();
       System.out.println(optional);
       //13.findAny() - useful in parallel
        //14.reduce()
//list.stream().reduce(0,(1,2)-> 1+2);




    }
}
