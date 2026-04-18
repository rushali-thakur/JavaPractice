import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.OptionalDouble;

public class AverageOfArray {
    public static void main(String[] args){
        int[] arr ={ 1,2,3,4,5,6,7,8,9,3,1,2,3};
        int sum = 0;
        int avg;
        for(Integer i : arr){
            sum = sum + i;
        }
        avg = sum / arr.length;
        System.out.println(avg);
        System.out.println("By java Stream");
        OptionalDouble avg1 = Arrays.stream(arr).average();
        System.out.println(avg1);

    }
}
