import java.util.Enumeration;
import java.util.Vector;

public class Enumarations {
    //only used for legacy classes like vector and stack
    public static void main(String[] args){
        Vector v = new Vector();
        v.add(100);
        v.add("rushali");
        v.add(1000);

        System.out.println(v);
        //using enumaration cursor for one by one retrival
        Enumeration e = v.elements();
        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }

    }
}
