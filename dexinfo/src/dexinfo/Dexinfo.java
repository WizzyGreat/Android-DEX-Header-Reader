package dexinfo;

import java.io.File;
import java.io.FileInputStream;

public class Dexinfo {
     public static void main(String[] args) {
        // Store DEX file information using Variables
        String dexPath = "/home/greatfavour/classes.dex";
        boolean fileExists = true;
        String fileName = "classes.dex";  // Add this - or extract from path
        
        try {
            File dexfile = new File(dexPath);
            long filesize = dexfile.length();
            
            FileInputStream fis = new FileInputStream(dexPath);
            byte[] magicBytes = new byte[8];  // Changed 'bytes' to 'byte'
            fis.read(magicBytes);
            fis.close();
            
            String dexmagic = new String(magicBytes, 0, 8);
            
            // Print info/output
            System.out.println("=== DEX FILE INFORMATION ===");  // Fixed quotes
            System.out.println("Path: " + dexPath);
            System.out.println("Filename: " + fileName);
            System.out.println("File size: " + filesize + " bytes");
            System.out.println("File exists: " + fileExists);
            System.out.println("Magic: " + dexmagic.replace("\n", "\\n").replace("\0", "\\0"));  // Fixed line
            
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}