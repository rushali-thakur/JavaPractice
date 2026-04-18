import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FindDuplicateNumber {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(12,12,1,5,45,65,65));
        HashSet hashSet = new HashSet<>();
        for(int i=0; i<=al.size()-1; i++){
            int a = al.get(i);
            if(hashSet.contains(a)){
                continue;
            }
            for(int j=i+1; j<al.size();j++){
                int b = al.get(j);
                if(a == b){
                    hashSet.add(a);
                    al.removeAll(hashSet);
                }
            }
        }
        System.out.println(hashSet);
        System.out.println(al);
    }
}
