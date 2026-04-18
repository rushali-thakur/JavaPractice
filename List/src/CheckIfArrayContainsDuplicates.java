import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class CheckIfArrayContainsDuplicates {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,1));
        HashSet<Integer> set = new HashSet<>();
        boolean containsDuplicate = false;
        for(int i=0; i<=list.size()-1; i++){
            for(int j=i+1; j<=list.size()-1; j++){
                if(list.get(i).equals(list.get(j))){
                    containsDuplicate = true;
                }
            }
        }
        if(containsDuplicate){
            System.out.println("yes it contains duplicate:");
        }
        else{
            System.out.println("it does not contains dkuplicate element");
        }
    }
}
