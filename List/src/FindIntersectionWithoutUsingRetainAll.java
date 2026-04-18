import java.util.*;

public class FindIntersectionWithoutUsingRetainAll {
    public static void main(String[] args){
ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));
    ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(4,5,6));
    HashSet<Integer> set = new HashSet<>();
    for(int i=0; i<=list.size()-1;i++){
        for(int j=0; j<=list2.size()-1;j++){
            if(list.get(i).equals(list2.get(j))){
                set.add(list.get(i));
            }
        }
    }
    System.out.println(set);


}
}