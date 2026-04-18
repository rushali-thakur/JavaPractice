import java.util.HashMap;

public class DuplicateWordsInGivenString {
    public static void main(String[] args) {
        String str = "rushikesh rushali rushikesh bhadoria rushali bhadoria rushikesh rushikesh rushali bhadoria rushali";
        String arr[] = str.split(" ");

        HashMap<String, Integer> hm = new HashMap<String, Integer>();
        //System.out.println(arr.length);
        for (int i = 0; i < arr.length; i++) {
            if (hm.containsKey(arr[i])) {
                continue;
            }
            int count = 1;

            //System.out.println(arr[i]);
            for (int j = i + 1; j < arr.length; j++) {

                String PrimaryElement = arr[i];
                String SecondaryElement = arr[j];
                if (PrimaryElement.equals(SecondaryElement)) {
                    if (hm.containsKey(arr[i])) {
                        hm.put(arr[i], ++count);
                        continue;
                    }
                    hm.put(arr[i], count);
                    //System.out.println(updatedHM);

                }

            }
        }
        System.out.println(hm);
    }
}
