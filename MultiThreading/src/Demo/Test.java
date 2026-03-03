package Demo;


class MyThread1 extends Thread {
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("i :" + i);	
			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException ie) {
				System.out.println(ie);
			}
		}	
}
class MyThread2 implements Runnable {
	@Override
	public void run() {
		for(int j=11;j<=20;j++) {
			System.out.println("j :" + j);
			try {
				Thread.sleep(1000);
			}
			catch (InterruptedException ie) {
				System.out.println(ie);
			}
		}
	}
}
public class Test {

	public static void main(String[] args) {
		MyThread1 t1 = new MyThread1();
		t1.start();
		MyThread2 t2 = new MyThread2();
		new Thread(t2).start();
	}
}


	


