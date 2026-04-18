public class SumOfDigits {
    public static void main(String[] args){
        int num = 123;
        int originalNo = num;
        int lastDigit ;
        int rem;
        int sum = 0;

        while(num>0) {
            lastDigit = num % 10;
            sum = sum + lastDigit;
            num = num / 10;
            System.out.println(sum);
        }
        System.out.println("final sum of digits : " + sum);
    }
}
