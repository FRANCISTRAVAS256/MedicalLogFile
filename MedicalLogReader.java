package hospital.system;

import java.io.*;
import java.util.Scanner;

public class MedicalLogReader {
    public static void main(String[] args) {
        // 1. Create the file object [cite: 71]
        File medicalLogFile = new File("medicalLogFile.txt");
        Scanner fileReader = null;

        try {
            // 2. Try to read the file [cite: 71]
            fileReader = new Scanner(medicalLogFile);
            System.out.println("--- Patient Medical Log Content ---");
            
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                System.out.println(line);
            }
        } 
        // 3. Catch specific errors 
        catch (FileNotFoundException e) {
            System.out.println("Error: The medical log file was not found! ");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } 
        // 4. Finally block to ensure the file is closed [cite: 69, 73]
        finally {
            if (fileReader != null) {
                fileReader.close();
                System.out.println("--- Connection to file closed successfully ---");
            }
        }
    }
}