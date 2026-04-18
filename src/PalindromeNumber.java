public class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121;
        int originalNum = num;
        int rev = 0;
        int digit;
        //boolean isPalindrome = false;

        while (num > 0) {

            digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;

        }
        if (rev == originalNum) {
            System.out.println("it is palindrome num : " + rev);
           // isPalindrome = true;

        }
       // if (isPalindrome == false)//this loop only works when it is true
        else {
            System.out.println("it is not a palindrome :" + rev);
        }

    }
}