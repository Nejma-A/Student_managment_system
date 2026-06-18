import java.io.File;
import java.io.IOException;
import java.util.Date;
public class FileManager {
   public static void createFile(String fileName){
        try{
           File file = new File(fileName);
             if(file.createNewFile()){
                System.out.println(
                    fileName + " created"
                );
             }
        }
        catch(IOException e){
            System.out.println(
                "File creation error"
            );
        }
    }
   public static void showFileInfo(
            String fileName){
        File file = new File(fileName);
        System.out.println("\n===== FILE INFO =====");
        System.out.println("Name: "+file.getName()
        );
        System.out.println("Path: " +
            file.getAbsolutePath()
        );
        System.out.println("Size: "+
            file.length() + " bytes");
        System.out.println( "Last Modified: " + new Date(file.lastModified())
        );
    }
}
