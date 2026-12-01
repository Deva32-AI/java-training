package day9.filehan;
import java.io.*;
import java.util.*;
import java.nio.file.*;

public class file {
    public static void main(String[] args) {
        try{
            FileWriter f=new FileWriter("sample.txt");
            
            f.close();
            
        }
         catch(IOException e){
             System.out.println(e);
         }
        
    }
    
}
