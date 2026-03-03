package pack1;
//import java.util.ArrayList;
import java.util.Collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;

import com.Example.DeptNoComparator;
import com.Example.Employee;
import com.Example.SalaryComparator;

import java.util.Collections;
public class Main {
	private static LinkedList<Employee> getEmployee() {
	LinkedList<Employee> lnklst = new LinkedList<> ();
		lnklst.add(new Employee(101,"Blake",5000,10,"Male"));
		lnklst.add(new Employee(102,"simon",6000,20,"Male"));
		lnklst.add(new Employee(103,"robin",7000,30,"Male"));
		lnklst.add(new Employee(104,"sruthi",3000,60,"Female"));
		lnklst.add(new Employee(105,"deva",8000,60,"Male"));
		lnklst.add(new Employee(106,"monica",9000,30,"Female"));
		lnklst.add(new Employee(107,"lokesh",2000,70,"Male"));
		lnklst.add(new Employee(108,"upendra",6000,40,"Male"));
		Employee zeroindex = lnklst.get(4);
		System.out.println(zeroindex);
		Employee remove = lnklst.pollLast();
		System.out.println(remove);
		return lnklst;
		
	}

	public static void main(String[] args) {
		List<Employee> lstemps = getEmployee();
		System.out.println("All The Employees before Sorting");
		System.out.println("==*==".repeat(10));
		for(Employee x : lstemps) {
			System.out.println(x);
		}
//		System.out.println("==*==".repeat(10));
//		System.out.println("All The Employees in the DeptNo order");
//		System.out.println("==*==".repeat(10));
//		for(Employee e : lstemps) {
//			if(e.getDeptno()==20) {
//				System.out.println(e);
//			}
//		}
		System.out.println("==*==".repeat(10));
		
		Collections.sort(lstemps);
		for(Employee y : lstemps) {
			System.out.println(y);
		}
		System.out.println("All the employees in the DeptNo order");
		System.out.println("==*==".repeat(10));
		
		Collections.sort(lstemps,new DeptNoComparator());
		for(Employee f : lstemps) {
			System.out.println(f);
		}
		System.out.println("All the employees in the salary order");
		System.out.println("==*==".repeat(10));
		Collections.sort(lstemps,new SalaryComparator());
		for(Employee h: lstemps) {
			System.out.println(h);
		}
	}

}
