package assignment;

public class program8 {
	public static void main(String[] args) {
        int rows = 5; 
                                               //p8 output not match
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                
                if ((i + j) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println(); 
        }
    }
}
