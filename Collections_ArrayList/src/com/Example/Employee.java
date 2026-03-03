package com.Example;

public class Employee implements Comparable<Employee> {
	private int empno;
	private String ename;
	private double salary;
	private int deptno;
	private String gender;
	public Employee(int empno, String ename, double salary, int deptno, String gender) {
		super();
		this.empno = empno;
		this.ename = ename;
		this.salary = salary;
		this.deptno = deptno;
		this.gender = gender;
	}
	public int getEmpno() {
		return empno;
	}
	public void setEmpno(int empno) {
		this.empno = empno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getDeptno() {
		return deptno;
	}
	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", ename=" + ename + ", salary=" + salary + ", deptno=" + deptno
				+ ", gender=" + gender + "]";
	}
	
	
	@Override
	public int compareTo(Employee o) {
		if(this.getDeptno() < o.getDeptno()) {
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
	
	
	
	
	
	
	
	


	