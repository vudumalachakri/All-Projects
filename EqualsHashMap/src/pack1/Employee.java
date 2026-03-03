package pack1;

import java.util.Objects;

public class Employee {
	private int Empno;
	private String Ename;
	
	public Employee(int empno, String ename) {
		super();
		Empno = empno;
		Ename = ename;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Empno, Ename);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Empno == other.Empno && Objects.equals(Ename, other.Ename);
	}
	public static void main(String[] args) {
		Employee e1 = new Employee(10,"Allen");
		Employee e2 = new Employee (10,"Allen");
		System.out.println(e1.equals(e2));
		System.out.println(e1==e2);
		System.out.println("HashCode of e1:" + e1.hashCode());
		System.out.println("HashCode of e2:" + e2.hashCode());
	}

}
