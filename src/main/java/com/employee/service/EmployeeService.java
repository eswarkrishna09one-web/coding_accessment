package com.employee.service;

import java.io.File;
import java.io.FileReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Employee;
import com.opencsv.CSVReader;

public class EmployeeService {
	private Path filePath;

	public EmployeeService(Path filePath) {
		// TODO Auto-generated constructor stub
		this.filePath = filePath;
	}
	
	public List<Employee> loadEmployees(){
		File file = this.filePath.toFile();
		List<Employee> employees = new ArrayList<>();

		try (CSVReader reader = new CSVReader(new FileReader(file))) {
			String[] line;
			boolean isHeader = true;

			while ((line = reader.readNext()) != null) {
				if (isHeader) { // Skip header
					isHeader = false;
					continue;
				}

				int id = Integer.parseInt(line[0]);
				String firstName = line[1];
				String lastName = line[2];
				double salary = Double.parseDouble(line[3]);
				Integer managerId = (line[4] == null || line[4].isEmpty()) ? null : Integer.parseInt(line[4]);

				employees.add(new Employee(id, firstName, lastName, salary, managerId));
			}

			// Print some records
			employees.stream().limit(10).forEach(System.out::println);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return employees;
	}

}
