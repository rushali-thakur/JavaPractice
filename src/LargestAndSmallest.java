//find largest and smallest no in array
public class LargestAndSmallest{
    public static void main(String[] args){
        int[] arr = {50,30,60,90};
        int largestNo = arr[0];
        int smallestNo = arr[0];
        for(int i=1; i<arr.length; i++){

                if(arr[i]>largestNo){
                    largestNo = arr[i]; //update largest element;
                }
                if(arr[i]<smallestNo){
                    smallestNo = arr[i]; //update smallest element;
                }
        }
        System.out.println("largestNo :" + largestNo);
        System.out.println("smallestNo : " + smallestNo);

    }
}