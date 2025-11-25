import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;


public class DataSaver {
    public static void main(String[] args) {
        int recordCount = 0;
        boolean check = false;
        ArrayList<String> records = new ArrayList<>();
        Scanner sc = new Scanner(System.in);



        do {
            String firstName = SafeInput.getNonZeroLenString(sc, "Enter First Name:");
            String lastName = SafeInput.getNonZeroLenString(sc, "Enter Last Name:");
            String email = SafeInput.getNonZeroLenString(sc, "Enter your email:");
            int yearOfBirth = SafeInput.getRangedInt(sc, "Enter Year of Birth:", 1900, 2025);
            String id = String.format("%06d", recordCount++);
            String record = firstName + ", " + lastName + ", " + id + ", " + email + ", " + yearOfBirth;

            records.add(record);


            boolean answer = SafeInput.getYNConfirmation(sc, "Do you have another record? [y/n]:");
            if(answer == true){
                check = false;
            }
            else{
                check = true;
            }
        }
        while(!check);

        String fileName = SafeInput.getNonZeroLenString(sc, "Enter File Name:");
        if (!fileName.endsWith(".csv")) {
            fileName = fileName + ".csv";
        }
        PrintWriter out = null;
        try {
            out = new PrintWriter(new File("src/" + fileName));
        } catch (FileNotFoundException e) {
            System.out.println("Could not create file: " + fileName);
            throw new RuntimeException(e);
        }
        for (String rec : records) {
            out.println(rec);
        }
        out.close();

    }
}
