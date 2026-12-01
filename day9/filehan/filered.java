package day9.filehan;

import java.io.File;
import java.util.Scanner;

public class filered {
    public static void main(String[] args) {
        try {
            File f = new File("sample.txt");
            Scanner scan = new Scanner(f);

            while (scan.hasNextLine()) {
                String data = scan.nextLine();
                System.out.println(data);
            }

            scan.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}