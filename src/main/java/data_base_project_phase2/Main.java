package data_base_project_phase2;

import java.util.ArrayList;

//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        // EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU");
        // emf.close();

        // Testing
        Employee e = new Employee();
        String EmployeeFilePath = "csv\\employee.csv";
        ArrayList<Employee> employees = e.ReadEmployeesFromCSV(EmployeeFilePath);

        Employee a = employees.get(0);

        System.out.print(a.getEmployeeID() + ",");
        System.out.print(a.getName() + ",");
        System.out.print(a.getTotalSalary() + ",");
        System.out.print(a.getEmail() + ",");
        System.out.print(a.getDateOfBirth() + ",");
        System.out.print(a.getNationalID() + ",");
        System.out.print(a.getLicenseNumber() + ",");
        System.out.print(a.getBranchID() + ",");
        System.out.print(a.getDepartement());
        System.out.println();

    }
}