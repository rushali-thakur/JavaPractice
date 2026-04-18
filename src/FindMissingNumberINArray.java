//how to find missing number in array
public class FindMissingNumberINArray{
    public static void main(String[] args){
        int[] num = {1,2,4,5};
        int sum = 0;
        int n = num.length+1;//because one number is missing
        int expectedSum = n * (n+1)/2;
        System.out.println("expectedSum:"+expectedSum);
        //for actual sum
        for(int i=0; i<= num.length-1; i++){
            sum = sum + num[i];
        }
        System.out.println("actualSum:" +sum);
        int actualSum = sum;
        int missingNum = expectedSum-actualSum;
        System.out.println("missingNum:" +missingNum);

    }
}