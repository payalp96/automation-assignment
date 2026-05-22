package assessmentsectionB;
import java.util.HashMap;
import java.util.Map;


public class p2 {
	 public static void main(String[] args) {
	        
	        Map<String, String> userCredentials = new HashMap<>();
	        
	        
	        userCredentials.put("admin_user", "Admin@123");
	        String testUser = "test_user_01";
	        userCredentials.put(testUser, "PassTest!5");
	        userCredentials.put("guest_account", "GuestPass99");

	        
	        for (Map.Entry<String, String> entry : userCredentials.entrySet()) {
	            String username = entry.getKey();
	            String password = entry.getValue();
	            simulateLogin(username, password);
	        }
	    }

	    private static void simulateLogin(String username, String password) {
	        System.out.println("Testing Login For: " + username);
	        
	        System.out.println("Execution Status: Complete\n");
	    }
	
}
