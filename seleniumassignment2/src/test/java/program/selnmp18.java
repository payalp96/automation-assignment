package program;


public class selnmp18 {
	  @Test(groups = {"smoke", "regression"}, dataProvider = "")
	    public void testLogin() {
	        System.out.println("Executing Login Test (Smoke & Regression)");
	    }

	    @Test(groups = {"smoke"}, dataProvider = "")
	    public void testDashboard() {
	        System.out.println("Executing Dashboard Test (Smoke Only)");
	    }
	    @Test(groups = {"regression"}, dataProvider = "")
	    public void testPayment() {
	        System.out.println("Executing Payment Test (Regression Only)");
	    }

	    @Test(dataProvider = "", groups = { "" })
	    public void testProfile() {
	        System.out.println("Executing Profile Test (No Group)");
	    }
}
