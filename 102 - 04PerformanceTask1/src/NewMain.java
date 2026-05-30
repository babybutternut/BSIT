/**
 *
 * @author Aveniel Lumacad
 */
import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

public class NewMain {
    public static void main(String args[]) {
        
        
        try {
            
        Path fp = Paths.get("\\img\\test.txt");
        BasicFileAttributes at = Files.readAttributes(fp, BasicFileAttributes.class);
        String check = Files.exists(fp) ? "File Exists" : "File does not Exist";
        String fname = fp.getFileName().toString();
        String Pdir = fp.getParent().toString();
        
            System.out.println("File Status: " + check);
            System.out.println("File Name: " + fname);
            System.out.println("Parent Directory: " + Pdir);
            System.out.println("File Size: " + at.size());
            System.out.println("File Created on: " + at.creationTime());
            
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
        
        System.out.println("");
    }
}
