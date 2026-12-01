package day9.filehan;
import java.util.*;
import java.io.*;
import java.nio.file.Files;

public class rep {
    public static void main(String[] args) {
        try{
            File f=new File("sample.txt");
        
            Scanner scan=new Scanner(f);
            String content=Files.readString(f.toPath());
            //   while(scan.hasNextLine()){
            //      content+=scan.nextLine();
            //      System.out.println(content);
            //  }
            //  scan.close();

            content=content.replace("Dharshini","Deva");

            FileWriter fw=new FileWriter("sample.txt");
            fw.write(content);
            fw.close();

             Scanner scan1=new Scanner(f);
             while(scan1.hasNextLine()){
                String data=scan1.nextLine();
                System.out.println(data);
            }
            scan1.close();

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
    
}
