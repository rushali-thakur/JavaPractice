public class StringContainsSubString {
    public static void main(String[] args){
        System.out.println(isContainsSubString("hey this is rushali thakur", "thakur"));
    }
    public static boolean isContainsSubString(String main, String subString){
        String str = main;
        return str.contains(subString);
    }

}
