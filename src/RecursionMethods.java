public class RecursionMethods {
    public static void main(String[] args) {
        recursion(100);
    }
    static int count = 1;
     public static void recursion(int a){
            System.out.println(count);
            count++;
            if (count<=a){
                recursion(a);
            }
        }

}
