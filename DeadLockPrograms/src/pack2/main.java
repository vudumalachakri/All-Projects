package pack2;

//import pack1.MyThread1;
//import pack1.MyThread2;

class MyThread1 extends Thread {
	Object obj1;
	Object obj2;
	public MyThread1(Object obj1, Object obj2) {
		this.obj1 = obj1;
		this.obj2 = obj2;
	}
	@Override
	public void run() {
		System.out.println(this.getName() +  " :is trying to acquire the lock on obj1");
		synchronized(obj1) {
			System.out.println(this.getName() + " : has acquired the lock on obj1");
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException ex) {
			ex.printStackTrace();
		}
		System.out.println(this.getName() +  " :is trying to acquire the lock on obj2");
		synchronized(obj2) {
			System.out.println(this.getName() + " : has acquired the lock on obj2");
		}
		
		System.out.println(this.getName() + " : is releasing the lock on obj2");
		
		}
		System.out.println(this.getName() + " : is releasing the lock on obj1");
	}
		
	 
	}
	
	
	
	
class MyThread2 extends Thread {
	Object obj1;
	Object obj2;
	public MyThread2(Object obj1, Object obj2) {
		super();
		this.obj1 = obj1;
		this.obj2 = obj2;
	}
	@Override
	public void run() {
		System.out.println(this.getName() +  " :is trying to acquire the lock on obj1");
		synchronized(obj1) {
			System.out.println(this.getName() + " : has acquired the lock on obj1");
		
		try {
			Thread.sleep(2000);
		}
		catch(InterruptedException ex) {
			ex.printStackTrace();
		}
		System.out.println(this.getName() +  " :is trying to acquire the lock on obj2");
		synchronized(obj2) {
			System.out.println(this.getName() + " : has acquired the lock on obj2");
		}
		
		System.out.println(this.getName() + " : is releasing the lock on obj2");
		
		}
		System.out.println(this.getName() + " : is releasing the lock on obj1");
	}
		
	}

public class main {

	public static void main(String[] args) {
		Object obj1 = new Object();
		Object obj2 = new Object();
		MyThread1 t1 = new MyThread1(obj1, obj2);
		t1.setName("Thread1");
		MyThread2 t2 = new MyThread2(obj1,obj2);
		t1.setName("Thread2");
		t1.start();
		t2.start();
		
	}

}
