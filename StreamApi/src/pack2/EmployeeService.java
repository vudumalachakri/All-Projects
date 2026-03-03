package pack2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import pack1.Employee;

public class EmployeeService {
	public static List<Employee> getEmployees(){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101,"simon","male",5000,10));
        employees.add(new Employee(102,"sruthi","female",3000,20));
        employees.add(new Employee(103,"Deva","male",6000,30));
        employees.add(new Employee(104,"Robin","male",4500,40));
        employees.add(new Employee(105,"Amrutha","female",3900,10));
        employees.add(new Employee(106,"Devaki","female",7000,70));
        employees.add(new Employee(107,"Arjun","male",8000,20));
        employees.add(new Employee(108,"Sheelavathi","female",6000,30));
        employees.add(new Employee(109,"Samara","male",5000,30));
        employees.add(new Employee(110,"Bharathi","female",5500,20));
        return employees;
    }
	
	
	
	/*
	public List<Employee> getEmployee(double sal) {
		long start = System.currentTimeMillis();
		return getEmployees()
				.stream()
				.filter(n-> n.getSalary()> sal)
				.toList(); 
	
		}
		*/
	/*
	public List<Employee> getEmployeesGreaterThangivenSal(double sal){
		return getEmployees()
				.stream()
				.filter(n->n.getSalary()>sal)
				.toList();
	}
	*/
	/*
	public List<String> getEmployeeNames(){
		return getEmployees()
				.stream()
				.map(a->a.getEname())
				.toList();
	}
	*/
	
	
	/*
	
	public Optional<Employee> getHighestPaidEmployee() {
	    return getEmployees()
	            .stream()
	            .max(Comparator.comparing(Employee::getSalary));
	}
	*/
	
	
	
	/*
	public double getAverageSalary() {
		return getEmployees()
				.stream()
				.mapToDouble(e->e.getSalary())
				.average()
				.getAsDouble();
	}
	*/
	/*
	
	public List<Integer> getEmployeeEmpNo(){
		return getEmployees()
				.stream()
				.map(Employee::getEmpno)
				.collect(Collectors.toList());
	}
	*/
	/*
	public List<Integer> getEmployeeDeptNo(){
		return getEmployees()
				.stream()
				.map(a->a.getDeptno())
				.toList();
	}
	*/
	/*
	public List<Double> getEmployeeSalaries(){
		return getEmployees()
				.stream()
				.map(a->a.getSalary())
				.toList();
	}
	*/
	/*
	public List<String> getEmployeeGender(){
		return getEmployees()
				.stream()
				.map(a->a.getGender())
				.toList();
	}
	*/
	/*

	public List<Employee> getTop3PaidEmployees(){
		return getEmployees() 
				.stream()
				.sorted(Comparator.comparing(e->((Employee) e).getSalary()).reversed())
				.limit(3)
				.toList();
	}
	*/
	/*
	public int getSumOfIntegers() {
	    List<Integer> numbers = Arrays.asList(4,2,9,0,1);
	    return numbers
	            .stream()
	            .mapToInt(i -> i.intValue())
	            .sum();
	}
	*/
	/*
	public boolean check() {
		return getEmployees()
				.stream()
				.allMatch(a->a.getSalary()>4000);			
	}
	*/
	/*
	public Map<Integer,List<Employee>> getGroupOfEmployees(){
		return getEmployees()
				.stream()
				.collect(Collectors.groupingBy(a->a.getDeptno()));
	}
	*/
	public Map<Integer,Long> getCountByDeptNo(){
		return getEmployees()
				.stream()
				.collect(Collectors.groupingBy(Employee::getDeptno,Collectors.counting()));
	}

				
				
	
	}
	
	
	
	

