package pack1;

public class Main {

	public static void main(String[] args)throws Exception {
		ClassA classa = new ClassA(10);
		ClassA cloned = (ClassA) classa.clone();	
		System.out.println("ClassA is Cloned");
		System.out.println(classa.getX());
		System.out.println(cloned.getX());
		System.out.println("====================================================");
		classa.setX(20);
		cloned.setX(30);
		System.out.println(classa.getX());
		System.out.println(cloned.getX());
	}

}
