package assessmentsectionB;

public class p3 {
	 public void login(String username, String password) {
	        System.out.println("Logging in with Username: " + username);
	       
	    }

	    public void login(String username, String password, int otp) {
	        System.out.println("Logging in with Username: " + username + " and OTP: " + otp);
	    }

	    public void login(long phoneNumber, String password) {
	        System.out.println("Logging in with Phone Number: " + phoneNumber);
	        
	    }

	    public static void main(String[] args) {
	        p3 auth = new p3();

	        auth.login("john_doe", "securePass123");
	        auth.login("admin", "pass456", 582194);
	        auth.login(9876543210L, "myPassword99");
	    }
	}

