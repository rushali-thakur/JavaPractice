//string manipulation practice

public class StringManipulation{
    public static void main(String[] args){
        String name = "rushali";
       // reverseString("rushali");
        palidromeString("naman");
        uppercaseandLowerCase("rushikesh");
        lowercase("THISISME");
        removeSpacesFromeString("this is me and my babu");

    }
    public static void reverseString(String name){
        String reverse = "";

        for(int i=name.length()-1; i>=0; i--){
            reverse = reverse + name.charAt(i);

        }
        System.out.println(reverse);
    }

    public static void palidromeString(String string){
        String reversed="";
        for(int i = string.length()-1; i>=0; i--) {
            reversed = reversed + string.charAt(i);
             // reversed = String.valueOf((string.charAt(i)))+reversed;
             if(reversed.equals(string)){
                 System.out.println(reversed+" it is palindorme");
             }
             else if(i==0){
                 System.out.println(reversed+" it is not palindorme");
             }
        }
    }
    public static void uppercaseandLowerCase(String string) {

        String upperCase = string.toUpperCase();
        System.out.println("upperCase : " +upperCase);
        }
        public static  void lowercase(String string){
        String lowerCase = string.toLowerCase();
        System.out.println("lowerCase : " +lowerCase);
        }
        public static void removeSpacesFromeString(String string){
        String remString = string.replaceAll(" ","");
        System.out.println(remString);
        }

}