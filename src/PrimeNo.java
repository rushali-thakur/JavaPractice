//Find prime no
public class PrimeNo {
    public static void main(String[] args) {
        int num = 7;
        boolean isPrime = true;
        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num - 1; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
            if (isPrime) {
                System.out.println("it is prime no : " + num);
            } else {
                System.out.println("it is not a prime no : " + num);
            }
        }

}