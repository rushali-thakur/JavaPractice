public class GetVowels {


    public static boolean isVowel(char ch){
        return (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U');
    }
    public static void main(String[] args){
        String str = "aeiou";
        char[] ch = str.toCharArray();
        int count =0;

        for(Character c : ch){
            if(isVowel(c)){

            }
        }
        System.out.println(count);
    }
}
