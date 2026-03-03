package pack3;

import java.util.List;
import java.util.Map;

import pack1.Employee;
import pack2.EmployeeService;

public class Main {

	public static void main(String[] args) {
		EmployeeService empService = new EmployeeService();
	
		//List<String> employees = empService.getEmployeesNames();
		//employees.forEach(System.out::println);
	//	List<Employee> employees = empService.getFemaleEmployees();
	//	employees.forEach(System.out::println);
	//	Optional<Employee> employees = empService.getHighestPaidEmployee();
	//	employees.ifPresent(System.out::println);
	//	List<Employee> employees = empService.getTop3HighestPaidEmployees();
	//	employees.forEach(System.out::println);
	//	List<Employee> employees = empService.getEmployee(5000);
	//	employees.forEach(System.out::println);
	//	List<Employee> employees = empService.getEmployeesGreaterThangivenSal(5000);
	//	employees.forEach(System.out::println);
	//	List<String> employees = empService.getEmployeeNames();
	//	employees.forEach(System.out::println);
	//	List<Employee> employees = empService.getEmployeeEmpno(101);
	//	employees.forEach(System.out::println);
//	Optional<Employee> employees = empService.getHighestPaidEmployee();
//	employees.ifPresent(System.out::println);
	//	List<Employee> employees = empService.getTop3PaidEmployees();
	//	employees.forEach(System.out::println);
	//	boolean flag = empService.check();
	//	System.out.println(flag);
	//	double averagesalary = empService.getAverageSalary();
	//	System.out.println(averagesalary);
	//	List<Integer> employees = empService.getEmployeeEmpNo();
	//	employees.forEach(System.out::println);
	//	List<Integer> employees = empService.getEmployeeDeptNo();
	//	employees.forEach(System.out::println);
	//	List<Double> employees = empService.getEmployeeSalaries();
	//	employees.forEach(System.out::println);
	//	List<String> employees = empService.getEmployeeGender();
	//	employees.forEach(System.out::println);
	//	List<Employee> employees = empService.getTop3PaidEmployees();
	//	employees.forEach(System.out::println);
		
	//	int sum = empService.getSumOfIntegers();
     //   System.out.println(sum);
	//	boolean flag = empService.check();
	//	System.out.println(flag);
	//	Map<Integer,List<Employee>> employees = empService.getGroupOfEmployees();
	//	employees.forEach((Key,Value) ->{
	//		System.out.println(Key + ":" + Value);
	//	});
		Map<Integer,Long> employees = empService.getCountByDeptNo();
		employees.forEach((Key,Value)->{
			System.out.println(Key + ":" + Value);
		});

	}
}



