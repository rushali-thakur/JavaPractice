public class PassNullArgument {
    public static void main(String[] args){
        test(null);

}
public static void test(Object o){
        System.out.println("object");
}
public static void test(String str){
        System.out.println("String");
    }
   /* public static void test(StringBuffer sb){
        System.out.println("String buffer");
    }*/
}