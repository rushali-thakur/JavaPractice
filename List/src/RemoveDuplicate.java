import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;

public class RemoveDuplicate {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(1,2,3,2,1,3,3,2,4,5,6,7));
        HashSet<Integer> set = new HashSet<>();
        for(int i=0 ; i<= list.size()-1; i++){
            if(set.contains(list.get(i))){
                continue;
            }
            for(int j=i+1; j<= list.size()-1; j++){
                if(list.get(i)==list.get(j)){
                    set.add(list.get(i));
                }
            }
        }
        System.out.println(set);
    }
}
