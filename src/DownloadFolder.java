import java.io.File;
import java.util.Arrays;

public class DownloadFolder {
    public static void main(String[] args){
        String path = "C://Users//Rushali Thakur//Downloads";
        File file = new File(path);

       File[] downloadDir =  file.listFiles();
        if (downloadDir != null) {
            Arrays.sort(downloadDir);
        }
        assert downloadDir != null;
        for(File e : downloadDir){
           if(e.isFile()){
               System.out.println("file : " + e.getName());
           }else if(e.isDirectory()){
               System.out.println("Diractory : " + e.getName());
           }else {
               System.out.println("unknown :" + e.getName());
           }
       }
    }
}
