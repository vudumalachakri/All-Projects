package Pack1;

class Shape{
	double findArea() {
		return 0;
	}
}
class Circle extends Shape {
	double radius;

	public Circle(double radius) {
		this.radius=radius;
		
	}
	@Override
	 double findArea() {
		return Math.PI *radius*radius;
	}

}
class Rectangle extends Shape {
	double length;
	double breadth;
	public Rectangle(double length,double breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	@Override
	double findArea() {
		return length*breadth;
	}
}



public class MainClass {

	
	public static void main(String[] args) {
		Shape s1=new Circle(4);
		System.out.println("Area of Circle :" + s1.findArea());
		Shape s2=new Rectangle(2,5);
		System.out.println("Area of Rectangle :" +s2.findArea());

	}
	
}	


