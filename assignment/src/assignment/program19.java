package assignment;
	
public class program19 {
	public static void main(String[] args) {
        System.out.println("Program Started...");
        try {
                                                   //p19
            int numerator = 10;
            int denominator = 0;
            int result = numerator / denominator; 
            System.out.println("Result: " + result); 

        } catch (ArithmeticException e) {
            
            System.out.println("Error Caught: You cannot divide by zero!");
            System.out.println("Exception message: " + e.getMessage());
        } finally {
            
            System.out.println("Execution finished (Cleanup complete).");
        }

        System.out.println("Program continues running after the block.");
    }
}
