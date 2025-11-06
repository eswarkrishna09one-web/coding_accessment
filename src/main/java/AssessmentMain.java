
/**
 * 
 */
import java.io.File;
import java.io.FileReader;
import java.lang.constant.Constable;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.employee.service.EmployeeService;
import com.employee.utils.Constants;
import com.employee.utils.EmployeeAnalyzer;
import com.example.model.Employee;
import com.opencsv.CSVReader;

/**
 * 
 */
public class AssessmentMain {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Path filePath = Paths.get("src", "main", "resources", "combined_employee_dataset.csv");
		EmployeeService employeeService = new EmployeeService(filePath);
		List<Employee> employees = employeeService.loadEmployees();
		// 1. which managers earn less than they should, and by how much -- report 1
		// 2. which managers earn more than they should, and by how much -- report 2
		// 3. which employees have a reporting line which is too long, and by how much -- report 3

		Map<Integer, Employee> hierarchy = EmployeeAnalyzer.buildHierarchy(employees);		
		Map<Integer,Employee> employeeMapAvgGenerated = EmployeeAnalyzer.computeAverages(hierarchy);
		
		Map<Integer,Employee> employeeReport1Generated = generateReport1(employeeMapAvgGenerated);
		for (Map.Entry<Integer,Employee> entry : employeeReport1Generated.entrySet()) {
			Employee employee = entry.getValue();
			System.out.println("AssessmentMain.main()"+employee);
		}
		Map<Integer,Employee> employeeReport2Generated = generateReport2(employeeMapAvgGenerated);
		for (Map.Entry<Integer,Employee> entry : employeeReport2Generated.entrySet()) {
			Employee employee = entry.getValue();
			System.out.println("AssessmentMain.main()"+employee);
		}
		System.out.println("AssessmentMain. levels> 4");

		employeeMapAvgGenerated.values().stream()
	    .filter(e -> EmployeeAnalyzer.calculateLevelsToTop(e, hierarchy) > Constants.MAX_ALLOWED_LEVELS)
	    .forEach(e -> System.out.printf("%s has an excessively long reporting line id %s salary %s,%n ", e.getFirstName(),e.getId(),e.getSalary()));

		
		
	}

	private static Map<Integer, Employee> generateReport1(Map<Integer, Employee> employeeMapAvgGenerated) {
		Map<Integer,Employee> employeeReport1 = new HashMap<>();
		for (Map.Entry<Integer, Employee> entry : employeeMapAvgGenerated.entrySet()) {
			Integer id = entry.getKey();
			Employee employee = entry.getValue();
			if(employee.getSalary() < (employee.getReporteeAvgSalary()*Constants.UNDERPAID_THRESHOLD) && employee.getReportees().size()!=0) {
				employeeReport1.put(id, employee);
			}
		}
		return employeeReport1;
	}
	
	private static Map<Integer, Employee> generateReport2(Map<Integer, Employee> employeeMapAvgGenerated) {
		Map<Integer,Employee> employeeReport2 = new HashMap<>();
		for (Map.Entry<Integer, Employee> entry : employeeMapAvgGenerated.entrySet()) {
			Integer id = entry.getKey();
			Employee employee = entry.getValue();
			if(employee.getSalary() > (employee.getReporteeAvgSalary()*Constants.OVERPAID_THRESHOLD) && employee.getReportees().size()!=0) {
				employeeReport2.put(id, employee);
			}
		}
		return employeeReport2;
	}

	


}
