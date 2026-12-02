package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import jakarta.persistence.*;
import java.nio.file.Path;
import java.time.LocalDate;

@Entity
@Table(name = "employees")

public class Employee {

    // ======================= Generated Here =====================
    @Id
    @Column(name = "employee_id", nullable = false)
    private Long EmployeeID;

    private String FirstName;
    private String LastName;
    @Column(name = "name", nullable = false)
    private String Name;

    private Double BaseSalary;
    private Double Bonus;
    @Column(name = "total_salary", nullable = false)
    private Double TotalSalary;

    @Column(name = "email", unique = true)
    private String Email;

    @Column(name = "national_id", nullable = false, unique = true)
    private String NationalID;

    @Column(name = "license_number", unique = true)
    private String LicenseNumber;

    @Column(name = "date_of_birth", nullable = false)
    private LocalDate DateOfBirth;

    // ========= Passed From another Class =================

    // @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval =
    // true)
    // private Vehicle VehicleID;

    // @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval =
    // true)
    // private Branch BranchID;

    // @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval =
    // true)
    // private Package PackageID;

    // @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval =
    // true)
    // private Event EventID;

    // TODO : ADD {Vehicle,Branch,Package,Event} after creating their classes

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department Department;

    @ManyToOne
    @JoinColumn(name = "supervisor_id")
    private Employee Supervisor;

    @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmployeePhone> EmployeePhoneNumbers = new ArrayList<>();

    @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> Payments = new ArrayList<>();

    public List<Payment> getPayments() {
        return Payments;
    }

    public void setPayments(Payment payment) {
        this.Payments.add(payment);
    }

    public void setDepartment(Department d) {
        this.Department = d;
        if (d != null)
            d.getEmployees().add(this);
    }

    public void setSupervisor(Employee s) {
        this.Supervisor = s;
    }

    public List<EmployeePhone> getPhones() {
        return EmployeePhoneNumbers;
    }

    public void addPhone(EmployeePhone p) {
        EmployeePhoneNumbers.add(p);
        p.setEmployee(this);
    }

    public Long getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(Long employeeID) {
        EmployeeID = employeeID;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getName() {
        return Name;
    }

    public void setName(String FirstName, String LastName) {
        Name = FirstName + " " + LastName;
    }

    public Double getBaseSalary() {
        return BaseSalary;
    }

    public void setBaseSalary(Double baseSalary) {
        BaseSalary = baseSalary;
    }

    public Double getBonus() {
        return Bonus;
    }

    public void setBonus(Double bonus) {
        Bonus = bonus;
    }

    public Double getTotalSalary() {
        return TotalSalary;
    }

    public void setTotalSalary(Double BaseSalary, Double Bonus) {
        TotalSalary = BaseSalary + Bonus;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public LocalDate getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(int day, int month, int year) {
        this.DateOfBirth = LocalDate.of(year, month, day);
    }

    public String getNationalID() {
        return NationalID;
    }

    public void setNationalID(String nationalID) {
        NationalID = nationalID;
    }

    public String getLicenseNumber() {
        return LicenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        LicenseNumber = licenseNumber;
    }

    public Department getDepartement() {
        return this.Department;
    }

    public Employee getSupervisor() {
        return Supervisor;
    }

    public static ArrayList<Employee> ReadEmployeesFromCSV(String CsvPath, List<Department> departments) {

        ArrayList<Employee> employees = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CsvPath))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] f = line.split(",");

                Employee employee = new Employee();

                employee.setEmployeeID(Long.parseLong(f[0]));

                employee.setFirstName(f[1]);
                employee.setLastName(f[2]);
                employee.setName(f[1], f[2]);

                Double base = Double.parseDouble(f[3]);
                Double bonus = Double.parseDouble(f[4]);
                employee.setBaseSalary(base);
                employee.setBonus(bonus);
                employee.setTotalSalary(base, bonus);

                employee.setEmail(f[5]);

                String[] d = f[6].split("/");
                int month = Integer.parseInt(d[0]);
                int day = Integer.parseInt(d[1]);
                int year = Integer.parseInt(d[2]);
                employee.setDateOfBirth(day, month, year);

                employee.setNationalID(f[7]);

                if (!f[8].isBlank()) {
                    employee.setLicenseNumber(f[8]);
                }

                if (!f[12].isBlank()) {

                    int id = Integer.parseInt(f[12]);
                    Department dep = departments.get(id - 1);
                    employee.setDepartment(dep);
                }

                employees.add(employee);

                line = br.readLine();
            }

        } catch (Exception ex) {

            System.out.println("You're Stupid for not expecting this: " + ex.getMessage());
            System.out.println("I'm in Employee ReadFile btw");
        }

        System.out.println("Employees Loaded Succesfulyy!!");
        return employees;
    }

    public static void AssignSupervisor(String PathCsv, List<Employee> employees) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[9].isBlank()) {

                    int employeeId = Integer.parseInt(arr[0]);
                    int supervisorId = Integer.parseInt(arr[9]);

                    employees.get(employeeId - 1).setSupervisor(employees.get(supervisorId - 1));
                }
                line = br.readLine();
            }

        } catch (Exception e) {
            System.out.println("I'm waiting for u in Employee.AssignSupervisor " + e.getMessage());
        }

        System.out.println("Supervisor was Assigned Succesfulyy!!");
    }

    public void DeleteEmployee(SessionFactory sessionFactory, Long id) {

        Session session = sessionFactory.openSession();

        try {

            Transaction transaction = session.beginTransaction();
            Employee e = session.get(Employee.class, id);
            System.out.println("Deleting Employee " + e.getName());
            session.remove(e);
            transaction.commit();
            System.out.println("Employee " + e.getName() + "was Deleted Succesfully");

        } catch (Exception e) {

            System.out.println(e.getMessage());

            if (session.getTransaction().isActive())
                session.getTransaction().rollback();

        } finally {
            session.close();
        }
    }

    // Previous Approach

    // boolean insertEmployee(EntityManagerFactory emf, Employee employee) {

    // EntityManager em = emf.createEntityManager();
    // try {
    // em.getTransaction().begin();

    // em.persist(employee);
    // em.getTransaction().commit();
    // System.out.println("Employee inserted succesfully : " + employee.Name);
    // return true;

    // } catch (Exception ex) {

    // System.out.println("STUPID!! you didn't ecpect : " + ex.getMessage());

    // if (em.getTransaction().isActive()) {
    // em.getTransaction().rollback();
    // }

    // return false;

    // } finally {
    // em.close();
    // }

    // }

    // public void InsertAllEmployees(EntityManagerFactory emf, String CSVPath,
    // List<Department> departments) {

    // ArrayList<Employee> employees = ReadEmployeesFromCSV(CSVPath, departments);

    // int failed = 0;

    // for (Employee e : employees) {
    // if (!e.insertEmployee(emf, e)) {
    // failed++;
    // }
    // }

    // System.out.println(employees.size() - failed + "have been Inserted
    // Successfully\tBUT " + failed
    // + "Insertions have failed due to ur programming skills");

    // }

}