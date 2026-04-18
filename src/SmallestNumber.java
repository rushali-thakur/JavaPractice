public class SmallestNumber {
    public static void main(String[] args){
        int num = 845542345;
        int smallestNum = 9;//bcoz 9 is largest single digit....
        while(num>0){
            int digit = num %10;
            if(digit < smallestNum){
                smallestNum = digit;
            }
            num = num/10;
        }
        System.out.println(smallestNum);
    }
}
