public class ArmstrongNumber {
    public static void main(String[] args){
        int num = 153;
        int originalNo = num;
        int armstrong = 0;
        int a = String.valueOf(num).length();

        while(num >0){
            int digit = num % 10;
            armstrong = (int) (armstrong +  Math.pow(digit, a));
            num = num/10;
        }
        if(armstrong == originalNo){
            System.out.println("it is armstrongNo :" + armstrong);
        }else{
            System.out.println("it is not a armstrong no :" + armstrong);
        }

    }
}
