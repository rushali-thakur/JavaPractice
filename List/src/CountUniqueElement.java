import java.util.LinkedHashSet;

public class CountUniqueElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3};

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println("Unique count: " + set.size());
    }
}