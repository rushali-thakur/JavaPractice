import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class RandomNumber {
    public static void main(String[] args){
        //1.
      /*  Random random = new Random();
        int num = random.nextInt(100);
        System.out.print(num);*/
        //2.
        /* int num = (int) (Math.random()*100);
        System.out.print(num);*/
        //3.
       int num =  ThreadLocalRandom.current().nextInt(1,20);
        System.out.print(num);


    }

}
