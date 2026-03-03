package pack1;

import java.util.concurrent.ArrayBlockingQueue;

class Thread1 extends Thread{
	ArrayBlockingQueue<Integer> abq;

	public Thread1(ArrayBlockingQueue<Integer> abq) {
		this.abq = abq;
	}

	@Override
	public void run() {
		try {
			for(int i =5;i<=7;i++) {
				Thread.sleep(2000);
				abq.put(i);
				System.out.println("Element added into Arrayblocking Queue :" + i);
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	}
	
	
	
	
}
class Thread2 extends Thread{
	ArrayBlockingQueue<Integer> abq;

	public Thread2(ArrayBlockingQueue<Integer> abq) {
		this.abq = abq;
	}
	@Override
	public void run() {
		try {
			for(int j = 1;j<=6;j++) {
				Thread.sleep(1000);
				abq.take();
				System.out.println("Take the element from the ArrayblockingQueue :"+ j );
				
			}
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
}

public class Test {

	public static void main(String[] args) {
		ArrayBlockingQueue<Integer> abq = new ArrayBlockingQueue<Integer>(4);
		abq.add(1);
		abq.add(2);
		abq.add(3);
		abq.add(4);
		Thread1 t1 = new Thread1(abq);
		Thread2 t2 = new Thread2(abq);
		t1.start();
		t2.start();
		

	}

}
