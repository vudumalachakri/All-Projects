package com.Example;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class main {
	private static LinkedList<Employee> getEmployees() {
		LinkedList<Employee> lstEmployees = new LinkedList<>();
		lstEmployees.add(new Employee(101,"Blake",5000,10,"Male"));
		lstEmployees.add(new Employee(102,"simon",6000,20,"Male"));
		lstEmployees.add(new Employee(103,"robin",7000,30,"Male"));
		lstEmployees.add(new Employee(104,"sruthi",3000,60,"Female"));
		lstEmployees.add(new Employee(105,"deva",8000,60,"Male"));
		lstEmployees.add(new Employee(106,"monica",9000,30,"Female"));
		lstEmployees.add(new Employee(107,"lokesh",2000,70,"Male"));
		lstEmployees.add(new Employee(108,"upendra",6000,40,"Male"));
		return lstEmployees;
	}

	public static void main(String[] args) {
		List<Employee> lstemps = getEmployees();
		System.out.println("all the Emlements in the list before sorting");
		System.out.println("==*==".repeat(10));
		
		Iterator<Employee> itr = lstemps.iterator();
		while(itr.hasNext()) {
			Employee e= itr.next();
			System.out.println(e);
			
		}
		
		//System.out.println("==*==".repeat(10));
		//System.out.println("All the female Employees");
		//System.out.println("==*==".repeat(10));
		//for(Employee x : lstemps) {
			//if(x.getGender() =="Female") {
				//System.out.println(x);
				
			//}
		//}
		
		//System.out.println("==*==".repeat(10));
		//for(Employee e : lstemps) {
			//if(e.getDeptno()==20 && e.getGender()=="Male" && e.getSalary() > 4000) {
				//System.out.println(e);
				
			//}
		//}
System.out.println("==*==".repeat(10));
		
       
       System.out.println("==*==".repeat(10));
       
       Collections.sort(lstemps);
       for(Employee e : lstemps) {
    	   System.out.println(e);
       }
		//itr = lstemps.iterator();
		
		//while(itr.hasNext()) {
			//Employee e= itr.next();
			
			//System.out.println(e);
			
			 //System.out.println(lstemps);
			
	//}
       System.out.println("All The Elements in the DeptNo Order");
       System.out.println("==*==".repeat(10));
       Collections.sort(lstemps,new DeptNoComparator());
       for(Employee x : lstemps) {
    	   System.out.println(x);
       }
       System.out.println("==*==".repeat(10));
       
       System.out.println("All The Elements in the Salaries Order");
       System.out.println("==*==".repeat(10));
       Collections.sort(lstemps,new SalaryComparator());
       for(Employee a : lstemps) {
    	   System.out.println(a);
       }
       
	}
}

