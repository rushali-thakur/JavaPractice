public class RemoveJunk{
    public static void main(String[] args){
        String junk = "@#%123rushali";
        String clean = junk.replaceAll("[^a-zA-Z]", "");
        System.out.println(clean);
    }
}