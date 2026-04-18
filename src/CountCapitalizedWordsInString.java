public class CountCapitalizedWordsInString {
    public static void main(String[] args) {
        int count = 0;
        String str = "MrsRushaliThakurRushikeshBhadoria";
        char[] arr = str.toCharArray();
        for (Character ch : arr) {
            if (ch >= 'A' && ch <= 'Z') {
                count++;
            }
        }
        System.out.println(count);
    }
}
