import java.util.HashSet;

public class LongestSubstringInString {
    public static void main(String[] args){
        String str = "abcabcbb";
        System.out.println(longestSubstringInString(str));
    }
    public static int longestSubstringInString(String str){
        int left = 0;
        int maxLength = 0;
        char[] s = str.toCharArray();
        HashSet<Character> set = new HashSet<>();
        for(int right=0; right<s.length; right++){
            if(set.contains(s[right])){
                set.remove(s[left]);
                left++;
            }
            set.add(s[right]);
            int currentCount = right - left +1;
            if( currentCount>maxLength){
                maxLength = currentCount;
            }
        }
        return maxLength;

    }
}
