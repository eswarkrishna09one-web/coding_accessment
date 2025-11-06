package com.employee.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.model.Employee;

public class EmployeeAnalyzer {

	public static Map<Integer, Employee> buildHierarchy(List<Employee> employees) {
		Map<Integer, Employee> employeeMap = new HashMap();
		for (Employee employee : employees) {
			employeeMap.put(employee.getId(), employee);
		}

		for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {
			Employee employee = entry.getValue();
			if (employee.getManagerId() != null) {
				Integer managerId = employee.getManagerId();
				Employee manager = employeeMap.get(managerId);
				List<Employee> reportees = manager.getReportees();
				reportees.add(employee);
				manager.setReportees(reportees);
				employeeMap.put(managerId, manager);
			}
		}
		return employeeMap;

	}

	public static Map<Integer,Employee> computeAverages(Map<Integer, Employee> employeeMap) {
		for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {
			Integer id = entry.getKey();
			Employee employee = entry.getValue();
			if (!employee.getReportees().isEmpty()) {
				List<Employee> reportees = employee.getReportees();
				Double average = reportees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
				employee.setReporteeAvgSalary(average);
				employeeMap.put(id, employee);
			}
		}
		return employeeMap;
	}
	
	/**
     * Calculates the number of levels from the given employee up to the top-most manager (CEO).
     *
     */
	public static int calculateLevelsToTop(Employee employee, Map<Integer, Employee> employeeMap) {
        int levels = 0;
        Integer managerId = employee.getManagerId();

        while (managerId != null) {
            levels++;
            Employee manager = employeeMap.get(managerId);
            if (manager == null) {
                break;
            }
            managerId = manager.getManagerId();
        }

        return levels;
    }

}
