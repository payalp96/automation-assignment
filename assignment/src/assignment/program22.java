package assignment;

class MyThread extends Thread {         //p22   not run
    
    
    @Override
    public void run() {
        System.out.println("New thread is running using 'extends Thread'.");
    }
}

public class program22 {
	public static void main(String[] args) {
        
        MyThread t1 = new MyThread();

        
        t1.start();
        
        System.out.println("Main thread continues to run...");
    }
}


