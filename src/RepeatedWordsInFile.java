import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class RepeatedWordsInFile {
    public static void main(String[] args) {
        int lineCount=0;
        int charCount=0;
        int wordCount=0;
        String path = "C://Users//Rushali Thakur//Downloads//excelBook//file.DOCX";
        HashMap<String, Integer> map = new HashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;
            while ((line = br.readLine()) != null) {
                //convert to lower case and remove punctuation
                line = line.toLowerCase().replaceAll("[^a-z]", "");

                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        map.put(word, map.getOrDefault(word, 0) + 1);
                    }
                }
            }
            br.close();

            //find most repeated words
            String maxWord = "";
            int maxCount = 0;
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                if (e.getValue() > maxCount) {
                    maxWord = e.getKey();
                    maxCount = e.getValue();
                }
            }
            System.out.println("max word : " + maxWord);
            System.out.println("maxCount :" + maxCount);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
