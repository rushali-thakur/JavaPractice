import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class FindCommonElement {
    public static void main(String[] args) {
        List<String> list = (Arrays.asList("rushali", "rushikesh", "rushali","rushikesh","dinki","rushi","anmol","rushi"));
        List<String> list2 = (Arrays.asList("rushali", "rushikesh"));
        LinkedHashSet<String> set = new LinkedHashSet<>();
        for (int i = 0; i <= list2.size() - 1; i++) {
            if (set.contains(list2.get(i))) {
                continue;
            }
            for (int j = i + 1; j <= list2.size() - 1; j++) {
                if (list2.get(i).equals(list2.get(j))) {
                    set.add(list2.get(j));
                }
            }
        }
        System.out.println(set);
    }
}
