package assignment;

public class multiplecatch {        
	public static void main(String[] args) {         //p20
        try {
            
            int result = 10 / 2; 
            int[] numbers = {1, 2, 3};
            
            System.out.println("Array value: " + numbers[5]); 
        } catch (ArithmeticException e) {
            System.out.println("Math Error: " + e.getMessage());

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: Index is out of range!");

        } catch (Exception e) {
          
            System.out.println("General Error: " + e.getMessage());
        } finally {
            System.out.println("Cleanup: Block execution finished.");
        }

        System.out.println("Program continues...");
    }
}


