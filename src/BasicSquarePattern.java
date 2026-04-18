public class BasicSquarePattern {
    public static void main(String[] args){
        String str = "*";
        for(int i=1; i<=4; i++){
            System.out.print(str);

            for(int j=2;j<=i;j++){
                System.out.print(" " +str);
            }
            System.out.println();
        }

    }
}
