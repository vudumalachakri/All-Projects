package pack1;

import java.util.TreeSet;

//import com.Example.Employee;

public class Main {
	private static TreeSet<Employee> getEmployee(){
		TreeSet<Employee> ts = new TreeSet<>(new SalaryComparator());
		ts.add(new Employee(101,"Blake",5000,10,"Male"));
		ts.add(new Employee(102,"simon",6000,20,"Male"));
		ts.add(new Employee(103,"robin",7000,30,"Male"));
		ts.add(new Employee(104,"sruthi",3000,60,"Female"));
		ts.add(new Employee(105,"deva",8000,60,"Male"));
		ts.add(new Employee(106,"monica",9000,30,"Female"));
		ts.add(new Employee(107,"lokesh",2000,70,"Male"));
		ts.add(new Employee(108,"upendra",6000,40,"Male"));
		return ts;
		
	}

	public static void main(String[] args) {
		TreeSet<Employee> employee =getEmployee();
		for(Employee x : employee) {
			System.out.println(x);
		}
		

	}

}
