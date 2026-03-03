package pack1;

interface A{
	public static void m1() {
		System.out.println("hi");
	}
}
class B implements A {
	public static void m1() {
		System.out.println("hello");
	}
}
public class Demo {

	public static void main(String[] args) {
		A a1 = new B();
		B.m1();
	}

}
