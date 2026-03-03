package pack1;


public class Employee implements Comparable<Employee> {
	private int Empno;
	private String Ename;
	private double Salary;
	private int Deptno;
	private String Gender;
	public Employee(int empno, String ename, double salary, int deptno, String gender) {
		super();
		Empno = empno;
		Ename = ename;
		Salary = salary;
		Deptno = deptno;
		Gender = gender;
	}
	
	public int getEmpno() {
		return Empno;
	}
	
	public void setEmpno(int empno) {
		Empno = empno;
	}
	
	public String getEname() {
		return Ename;
	}
	
	public void setEname(String ename) {
		Ename = ename;
	}
	
	public double getSalary() {
		return Salary;
	}
	
	public void setSalary(double salary) {
		Salary = salary;
	}
		public int getDeptno() {
		return Deptno;
	}
	
	public void setDeptno(int deptno) {
		Deptno = deptno;
	}
	
	public String getGender() {
		return Gender;
	}
		public void setGender(String gender) {
		Gender = gender;
	}

		@Override
		public String toString() {
			return "Employee [Empno=" + Empno + ", Ename=" + Ename + ", Salary=" + Salary + ", Deptno=" + Deptno
					+ ", Gender=" + Gender + "]";
		}

		@Override
		public int compareTo(Employee o) {
			if(this.getDeptno()< o.getDeptno()) {
				return -1;
			}
			else if (this.getDeptno() > o.getDeptno()) {
				return 1;
			}
			else {
			return 0;
			}
		}
		
		
}
