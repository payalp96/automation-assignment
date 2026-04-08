package assignment;

public class program10 {
	  public static void main(String[] args) {
	        int n = 3; 

	        
	        for (int i = 1; i <= n; i++) {
	                                                 //p10
	            for (int j = i; j < n; j++) {
	                System.out.print("  ");
	            }
	            
	            for (int k = 1; k <= (2 * i - 1); k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	        
	     
	        for (int i = n - 1; i >= 1; i--) {
	            
	            for (int j = n; j > i; j--) {
	                System.out.print("  ");
	            }
	            
	            for (int k = 1; k <= (2 * i - 1); k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	    }

}
