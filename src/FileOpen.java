import javax.swing.text.Style;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class FileOpen {
    public static void main(String[] args){
        String path = "C://Users//Rushali Thakur//Downloads//sampleFile.pdf";
        File file = new File(path);
        if(!Desktop.isDesktopSupported()){
            System.out.println("it is not supported.");
            return;
        }
        else{
            System.out.println(" it is desktop supported.");
        }
        Desktop desktop = Desktop.getDesktop();
        if(file.exists()){
            try {
                desktop.open(file);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
