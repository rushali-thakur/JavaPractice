public class NumbersStartingWithOneInArray {
    public static void main(String[] args){
        int[] arr = {12,56,897,123,76348,12334};
        for(int num : arr){
            String str = String.valueOf(num);
            if(str.startsWith("1")){
                System.out.println(num);
            }
        }
    }
}
