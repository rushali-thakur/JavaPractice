import java.util.Arrays;

public class MakingPassword {
    public static void main(String[] args){
        String str = "Rushali@123";
        System.out.println(str);

        char[] charPassword = {'s', 'e', 'c', 'r', 'e', 't', '1', '2', '3'};
        System.out.println("Char Password: " + Arrays.toString(charPassword));

        Arrays.fill(charPassword, '*');
        System.out.println("Char Password: " + Arrays.toString(charPassword));
    }
}
