public class PrintNameWithoutUsingLoop {
    public static void main(String[] args){
    namePrint(1);
    }
    public static void namePrint(int n){

        if(n>5){
            return;
        }
        System.out.println("Rushali");
       namePrint(n+1);

    }
}
