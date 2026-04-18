public class FindMissingNumber {
    public static void main(String[] args){
        int n=20 ;
        int missingNum;
        int expectedSum ;
        int actualSum = 0;
        int[] num = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,18,19,20};
        expectedSum =  n * (n+1)/2;
        for(int no : num){
            actualSum = actualSum + no;

        }
        System.out.println(actualSum);
        System.out.println(expectedSum);
        missingNum = expectedSum - actualSum;
        System.out.println("missing no is :" + missingNum);

    }
}
