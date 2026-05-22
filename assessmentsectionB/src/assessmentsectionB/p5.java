package assessmentsectionB;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class p5 {
	
	    private static final String FILE_NAME = "results.txt";

	    public static void logLogin(String username, String status) {
	      
	        LocalDateTime now = LocalDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	        String timestamp = now.format(formatter);

	   
	        String logEntry = String.format("[%s] User: %s - Status: %s\n", timestamp, username, status);

	     
	        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
	            writer.write(logEntry);
	        } catch (IOException e) {
	            System.err.println("Error writing to log file: " + e.getMessage());
	        }
	    }
	    public static void main(String[] args) {
	      
	        logLogin("alice_dev", "Pass");
	        logLogin("bob_test", "Fail");
	        
	        System.out.println("Login attempts logged to " + FILE_NAME);
	    }
	}

