public class ConvertStringToIntegerWithoutUsingParse {
    public static void main(String[] args) {
        String s = "1234";
        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int digit = c - '0';
            num = num * 10 + digit;
        }
        System.out.println(num);
    }
}
