package assessmentsectionB;

class InvalidLoginException extends Exception {
    public InvalidLoginException(String msg) { super(msg); }
}

public class p4 {
	 static void login(String user, String pass) throws InvalidLoginException {
	        if (!"admin".equals(user) || !"123".equals(pass)) {
	            throw new InvalidLoginException("Incorrect username or password.");
	        }
	        System.out.println("Login successful!");
	    }
	 public static void main(String[] args) {
	        try {
	            login("wrong_user", "wrong_pass"); 
	        } catch (InvalidLoginException e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	        System.out.println("Program continues running safely.");
	    }
	}


