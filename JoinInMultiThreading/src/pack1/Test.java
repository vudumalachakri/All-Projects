package pack1;

class MyThread1 extends Thread 
{
	
	
	@Override
	public void run() {
		
		for (int i = 1; i <= 10; i++) {
			System.out.println("i = " + i);
			
			try {
				Thread.sleep(2000); // 2 seconds
				//MyThread2 t2 = new MyThread();
				//if (i == 6) {
					//t2.join();
				//}
			}
			catch(Exception  ie) {
				System.out.println(ie);
			}
		}
		
	}
}

class MyThread extends Thread {
	
	@Override
	public void run() {
		for (int j = 11; j <= 20; j++)
		{
			System.out.println("j = " + j);
			try {
				Thread.sleep(2000);
			}
			catch(Exception  ie) {
				System.out.println(ie);
			}
		}
	}
	
}
public class Test {

	public static void main(String[] args) {
		
		MyThread1 t1 = new MyThread1();
		MyThread t2 = new MyThread();
		t1.start();
		t2.start();			
		
		
		
	}

}
