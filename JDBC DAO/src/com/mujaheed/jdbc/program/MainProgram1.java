package com.mujaheed.jdbc.program;
import com.mujaheed.jdbc.dao.EmployeeDao;
import com.mujaheed.jdbc.entity.Employee;

import java.util.Scanner;

public class MainProgram1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Employee Id : ");
		int input1 = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter First name : ");
		String input2 = sc.nextLine();
		System.out.print("Enter Last name : ");
		String input3 = sc.nextLine();
		System.out.print("Enter joining date : ");
		String input4 = sc.nextLine();
		System.out.print("Enter Email Address : ");
		String input5 = sc.nextLine();
		System.out.print("Enter Mobile no : ");
		String input6 = sc.nextLine();
		
		Employee employee = new Employee(input1,input2,input3,input4,input5,input6);
		
		EmployeeDao employeeDao = new EmployeeDao();
		employeeDao.insertEmployee(employee);
		employeeDao.accessAllEmployees();
		
		sc.close();

	}

}
