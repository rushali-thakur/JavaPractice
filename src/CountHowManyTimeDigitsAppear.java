

public class CountHowManyTimeDigitsAppear{
    public static void main(String[] args){
         int num = 12233334;
         int digit = 3;
         int count = 0;

         while(num>0){
             int lastNum = num %10;
             if(lastNum == digit){
                 count++;
             }
             num = num/ 10;
         }
         System.out.println(count);
    }
}