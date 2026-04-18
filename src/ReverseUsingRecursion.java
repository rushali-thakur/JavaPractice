public class ReverseUsingRecursion {
    public static void main(String[] args) {
        int reversed = recursiveReverse(1234,0);
        System.out.print(reversed);

    }

    public static int recursiveReverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }

        rev = rev *10 + (n%10);
        return recursiveReverse(n/10,rev);
    }


}