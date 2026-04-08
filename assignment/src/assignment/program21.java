package assignment;

class MyThread implements Runnable {         //p21
    
    
    @Override
    public void run() {
        System.out.println("Thread is currently running...");
    }
}

public class program21 {
	public static void main(String[] args) {
        
        MyThread myRunnable = new MyThread();

       
        Thread thread = new Thread(myRunnable);

        
        thread.start();
    }
}


