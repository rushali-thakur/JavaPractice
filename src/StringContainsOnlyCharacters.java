public class StringContainsOnlyCharacters {
    public static void main(String[] args){
       String str = "rushali12";
       boolean isValid = true;
       for(char ch : str.toCharArray()){
           if(!((ch>='a' && ch<= 'z') || (ch>='A' && ch<='Z'))){
               isValid = false;
               break;
           }
       }
       if(isValid){
           System.out.println("only alphabates");
       }else{
           System.out.println("contains another words ");

       }
    }
}
