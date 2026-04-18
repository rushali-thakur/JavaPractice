import java.io.File;
import java.io.IOException;

public class NewFileCreation {
    public static void main(String[] args){
        String path = "C://Users//Rushali Thakur//Downloads//folder//sampleFile.pdf";
        File file = new File(path);
        try {
            boolean flag = file.createNewFile();
            if(flag){
                System.out.println("file is created");
            }else{
                System.out.println("file is already exist.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
