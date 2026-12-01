package data_base_project_phase2;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "departements")

public class Department {

    // ================ Generated Here ===================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long DepartmentID;

    @Column(name = "department_name")
    private String DepartmentName;

    // ============= Passed from another Class ==========

    @JoinColumn(name = "manager_id")
    private Employee Manager;

    @Column(name = "branch_id")
    private Long BranchID;

    @OneToMany(mappedBy = "Department", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> employees = new ArrayList<>();

    public Employee getManager() {
        return Manager;
    }

    public Long getBranchID() {
        return BranchID;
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

    public void setBranchID(Long ID) {
        this.BranchID = ID;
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
                Long BranchID = Long.parseLong(s[3]);

                Department d = new Department();
                d.setDepartmentID(id);
                d.setDepartmentName(name);
                d.setBranchID(BranchID);

                // Manager will be assigned after Reading the file of employees to point at the
                // whole object

                departements.add(d);

                line = br.readLine();
            }

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        return departements;
    }

    public static void AssignManager(String PathCsv, List<Department> departments,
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

        } catch (Exception e) {
            System.out.println(e.getMessage());

        }
    }

    // boolean InsertDepartment(EntityManagerFactory emf, String PathCsv, Department
    // departement) {

    // EntityManager em = emf.createEntityManager();

    // try {

    // em.getTransaction().begin();
    // em.persist(departement);
    // em.getTransaction().commit();

    // System.out.println(departement.getDepartmentName() + " inserted");
    // return true;

    // } catch (Exception e) {

    // System.out.println(e.getMessage());

    // if (em.getTransaction().isActive())
    // em.getTransaction().rollback();

    // return false;

    // } finally {
    // em.close();
    // }
    // }

    // public void InsertAllDepartments(EntityManagerFactory emf, String PathCsv) {

    // List<Department> departements = ReadAllDepartments(PathCsv);

    // int failed = 0;

    // for (Department d : departements)
    // if (!InsertDepartment(emf, PathCsv, d))
    // failed++;

    // System.out.println("this many failed ==> " + failed);

    // }

}
