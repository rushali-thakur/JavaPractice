public class LargestNumber {
    public static void main(String[] args){
        int num = 125369;
        int largestNum = 0;//bcoz 0 is smallest digit...

        while(num>0){
            int digit = num % 10;
            if(digit > largestNum){
                largestNum=digit;
            }
            num = num/10;
        }
        System.out.println(largestNum);
    }
}
