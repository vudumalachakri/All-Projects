package pack1;

//import Demo.MyThread1;
//import Demo.MyThread1.MyThread2;

class MyThread1 extends Thread {
	@Override
	public void run() {
		System.out.println("Entry :" + this.getName());
		for(int i=1;i<=10;i++) {
			System.out.println("i :" + i);	
			try {
				Thread.sleep(1000);
			}
			catch (Exception ie) {
				System.out.println(ie);
			}
		}	
}
}
class MyThread2 implements Runnable {
	@Override
	public void run() {
		System.out.println("Entry : " + Thread.currentThread().getName());
		for(int j=11;j<=40;j++) {
			System.out.println("j :" + j);
			try {
				Thread.sleep(1000);
			}
			catch (Exception ie) {
				System.out.println(ie);
			}
		}
	}
}

public class Main {

	public static void main(String[] args) {
		MyThread1 t1 = new MyThread1();
		t1.start();
		
		MyThread2 t2 = new MyThread2();
		Thread t22 = new Thread(t2);
		//t22.setDaemon(true);
		t22.isDaemon();
		t22.start();
		//t22.isDaemon();
		
		}
}


