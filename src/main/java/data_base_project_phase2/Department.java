package data_base_project_phase2;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "departments")

public class Department {

    @Id
    @Column(name = "department_id")
    private Long DepartmentID;

    @Column(name = "department_name")
    private String DepartmentName;

    // ============= Passed from another Class ==========

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee Manager;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @OneToMany(mappedBy = "Department", cascade = CascadeType.PERSIST, orphanRemoval = false)
    private List<Employee> employees = new ArrayList<>();

    public Employee getManager() {
        return Manager;
    }

    public Branch getBranch() {
        return this.branch;
    }

    public Long getDepartmentID() {
        return DepartmentID;
    }

    public void setDepartmentID(Long departmentID) {
        DepartmentID = departmentID;
    }

    public String getDepartmentName() {
        return DepartmentName;
    }

    public void setBranchID(Branch branch) {
        this.branch = branch;
    }

    public void setDepartmentName(String departmentName) {
        DepartmentName = departmentName;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Employee e) {
        employees.add(e);
    }

    public void setManager(Employee manager) {
        this.Manager = manager;
    }

    public static List<Department> ReadAllDepartments(String CsvPath) {

        List<Department> departements = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CsvPath))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                Long id = Long.parseLong(s[0]);
                String name = s[1];

                Department d = new Department();
                d.setDepartmentID(id);
                d.setDepartmentName(name);

                departements.add(d);

                line = br.readLine();
            }
            System.out.println("Departments Loaded Succesfulyy!!");

        } catch (Exception ex) {
            System.out.println("I can't Read Departments ToT SOS : " + ex.getMessage());
        }

        return departements;
    }

    public static void AssignManagers(String PathCsv, List<Department> departments,
            List<Employee> employees) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[2].isBlank()) {

                    int deptartmentId = Integer.parseInt(arr[0]);
                    int managerId = Integer.parseInt(arr[2]);

                    departments.get(deptartmentId - 1).setManager(employees.get(managerId - 1));
                }
                line = br.readLine();
            }
            System.out.println("Department now has Manager");

        } catch (Exception e) {
            System.out.println("I'm in Department Assign Manager !! " + e.getMessage());

        }
    }

    public static void AssignBranchs(String PathCsv, List<Department> departments,
            List<Branch> branchs) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[3].isBlank()) {

                    int deptartmentId = Integer.parseInt(arr[0]);
                    int branchId = Integer.parseInt(arr[3]);

                    departments.get(deptartmentId - 1).setBranchID(branchs.get(branchId - 1));
                }
                line = br.readLine();
            }
            System.out.println("Departments now have Branches ");

        } catch (Exception e) {
            System.out.println(" Department.AssignBranch has fialed :( " + e.getMessage());
        }
    }

}
