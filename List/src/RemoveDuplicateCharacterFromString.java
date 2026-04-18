import java.util.LinkedHashSet;

public class RemoveDuplicateCharacterFromString {
    public static void main(String[] args){
        String str = "aabbccdef";
        char arr[] = str.toCharArray();
        LinkedHashSet<Character>set = new LinkedHashSet<>();
        for(char ch : arr){
            if(set.contains(ch)){
                break;
            }
            set.add(ch);

        }
        System.out.println(set);
    }
}
