import java.util.Arrays;

public class MatrixAddition {
    public static void main(String[] args){
        int[][] A = {
                {10,11},
                {12,13}
        };
        int[][] B = {
                {10,11},{12,13}
        };
        int[][] result = new int[2][2];
        for(int i=0; i<2; i++){
            for(int j=0; j<2; j++){
                result[i][j]=A[i][j]+B[i][j];
            }
        }
        System.out.println("Addition:");
        for(int[] r : result){
            System.out.println(Arrays.toString(r ));
        }
    }
}
