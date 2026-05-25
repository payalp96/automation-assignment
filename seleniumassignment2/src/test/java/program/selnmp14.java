package program;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class selnmp14 {
	  public boolean facebookLogin(String username, String password) {
	        if ("validUser@gmail.com".equals(username) && "securePass123".equals(password)) {
	            return true; 
	        }
	        return false;
	    }
	  @ParameterizedTest(name = "Run {index}: Username={0}, Password={1}, Expected Success={2}")
	    @CsvSource({
	        "validUser@gmail.com,   securePass123,  true",
	        "wrongUser@gmail.com,   securePass123,  false",
	        "validUser@gmail.com,   wrongPassword,  false",
	        "'',                    password123,    false"
	    })
	  
	  void testFacebookLogin(String username, String password, boolean expectedResult) {
	        
	        boolean actualResult = facebookLogin(username, password);

	        
	        Assertions.assertEquals(expectedResult, actualResult, 
	            "Login result did not match expectations for user: " + username);
	    }
	}

