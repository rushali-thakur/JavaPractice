public class NumberContainsSpecificDigit {
    public static void main(String[] args) {
        int num = 12345;
        int digit = 1;
        boolean found = false;
        while (num > 0) {
            int lastDigit = num % 10;
            if (lastDigit == digit) {
                found = true;
               break;
            }
            num = num/10;
        } if(found){
            System.out.println("digit found : " + digit);
        }else {
            System.out.println("there is no digit like this");
        }
    }
}