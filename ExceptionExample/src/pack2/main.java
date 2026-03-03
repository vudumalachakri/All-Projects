package pack2;
class MyException extends Exception {
	public MyException(String  m) {
		super(m);
	}
}
public class main {

	public static void main(String[] args) {
		try {
			throw new MyException ("this is custom Exception");
		}
		catch(MyException ex) {
			System.out.println("MyException");
			System.out.println(ex.getMessage());
			}
	}
}


