package com.mujaheed.jdbc.dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mujaheed.jdbc.entity.Employee;

public class EmployeeDao {
	
	public void insertEmployee(Employee employee) {
		DataBaseManagment.loadDriver();
		Connection connection = DataBaseManagment.createConnection();
		Statement statement = DataBaseManagment.createStatement(connection);
		
		String sql = "INSERT INTO employee_info VALUES(";
		sql += employee.getEmployeeId()+",";
		sql += "'"+employee.getFirstName()+"',";
		sql += "'"+employee.getLastName()+"',";
		sql += "'"+employee.getDateOfJoining()+"',";
		sql += "'"+employee.getEmailAddress()+"',";
		sql += "'"+employee.getMobileNumber()+"'";
		sql += ");";
		
		int noOfRowsEffected = DataBaseManagment.executeDml(statement, sql);
		if(noOfRowsEffected != 0) {
			System.out.println("recode saved successfully");
		}
		DataBaseManagment.closeStatement(statement);
		DataBaseManagment.closeConnection(connection);
		
		
	}
	
	public void accessAllEmployees() {
		DataBaseManagment.loadDriver();
		Connection connection = DataBaseManagment.createConnection();
		Statement statement = DataBaseManagment.createStatement(connection);
		
		String sql = "SELECT * FROM employee_info;";
		ResultSet resultSet = DataBaseManagment.createresultSet(statement, sql);
		
		try {
			while(resultSet.next()) {
				Employee employee = new Employee();
				employee.setEmployeeId(resultSet.getInt("emp_id"));
				employee.setFirstName(resultSet.getString("first_name"));
				employee.setDateOfJoining(resultSet.getString("joining_date"));
				employee.setEmailAddress(resultSet.getString("email_address"));
				employee.setMobileNumber(resultSet.getString("mobile_no"));
				
				System.out.println(employee);
				/*int id = resultSet.getInt("emp_id");
				String firstName = resultSet.getString("first_name");
				
				System.out.println("Employee id : "+id);
				System.out.println("Employee first name : "+ firstName);*/
			}
			
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}
		DataBaseManagment.closeStatement(statement);
		DataBaseManagment.closeConnection(connection);
		DataBaseManagment.closeResultSet(resultSet);
		
	}

}
