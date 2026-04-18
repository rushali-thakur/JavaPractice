public class StringContainsOnlyDigits {
    public static void main(String[] args){
        String str = "1234";
        boolean isValid = true;
        for(char ch : str.toCharArray()){
            if(!(ch>='0' && ch<='9')){
                isValid = false;
                break;
            }
        }
        if(isValid){
            System.out.println("only digits");
        }else{
            System.out.println("other characters");
        }
    }
}
