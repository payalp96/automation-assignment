package assignment;

public class program26 {                //p26      not run
	
	public static void main(String[] args) {
        int[] sourceArray = {10, 20, 30, 40, 50};
        int[] destinationArray = new int[5];

        
        System.arraycopy(sourceArray, 0, destinationArray, 0, sourceArray.length);

      
        for (int i : destinationArray) {
            System.out.print(i + " ");
        }
    }
}

}
