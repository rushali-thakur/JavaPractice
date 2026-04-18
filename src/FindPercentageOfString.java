public class FindPercentageOfString {
    public static void main(String[] args) {
        String str = "RushaliThakur0522@gmail.com";
        int total = str.length();
        int upperCase = 0, lowerCase = 0, digit = 0, special = 0;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isUpperCase(c)) {
                upperCase++;
            } else if (Character.isLowerCase(c)) {
                lowerCase++;
            } else if (Character.isDigit(c)) {
                digit++;
            } else {
                special++;
            }
        }
        System.out.println("UpperCase : " + (upperCase * 100.0) / total);
        System.out.println("lowerCase : " + (lowerCase * 100.0) / total);
        System.out.println("digit : " + (digit * 100.0) / total);
        System.out.println("SpecialCharacter : " + (special * 100.0) / total);
    }
}
