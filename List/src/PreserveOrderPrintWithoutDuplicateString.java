import java.util.LinkedHashSet;

public class PreserveOrderPrintWithoutDuplicateString {
    public static void main(String[] args){
        String str = "banana";
        char arr[] = str.toCharArray();
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for(Character ch : arr){
             set.add(ch);
        }
        System.out.println(set);
    }
}
