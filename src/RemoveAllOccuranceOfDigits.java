public class RemoveAllOccuranceOfDigits {
    public static void main(String[] args){
        int num = 123432;
        int anotherNum;
        int count =0;
        int digit = 3;

        while (num > 0) {
            int lastNum =num % 10;
            if(lastNum == digit){
                count++;
            }
            num = num/10;
        }
        System.out.println(count);

    }
}
