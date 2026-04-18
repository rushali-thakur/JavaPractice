public class FibonacciSeries {
    public static void main(String[] args){
        int num = 5;
        int fibo = 0;
        for(int i=0; i<=5; i++){
            fibo = fibo + i;
            System.out.println(fibo);
        }
        System.out.println("sum of fibonacci series:" +fibo);
    }
}
