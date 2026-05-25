package program;



public class selnmp19 {
	 
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        
        return new Object[][] {
            { "admin", "admin123" },
            { "user1", "pass123" },
            { "user2", "securePass" }
        };
    }

    
    @Test(dataProvider = "loginData", groups = { "" })
    public void testLogin(String username, String password) {
        System.out.println("Testing login with: " + username + " | " + password);
    }
}

