import java.io.*;

public class CopyFileFileHandling{
    public static void main(String[] args){
        copyFile();
    }
    public static void copyFile(){
        File file = new File("C://Users//Rushali Thakur//Downloads//sampleFile.pdf");
        File copiedFile = new File("C://Users//Rushali Thakur//Downloads//sampleFileCopied.pdf");

        try {
            FileInputStream fis = new FileInputStream(file);
            FileOutputStream fos = new FileOutputStream(copiedFile);
            int i;
            while (true) {
                try {
                    if ((i = fis.read()) != 1){
                        fos.write(i);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);

        }



    }
}