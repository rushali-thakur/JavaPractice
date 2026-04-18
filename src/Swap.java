public class Swap{
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        int c= 0;
        a = a+b; //30
        b = a-b; //30-20=10
        a = a-b; //30-10=20
        System.out.println("a:"+a +"and b:"+b);
    }
}