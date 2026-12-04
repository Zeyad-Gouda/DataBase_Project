package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import java.nio.file.Path;
import java.time.LocalDate;

@Entity
@Table(name = "employees", indexes = {
        @Index(name = "idx_employee_department", columnList = "department_id"),
        @Index(name = "idx_employee_payment", columnList = "payment_id"),
        @Index(name = "idx_employee_branch", columnList = "branch_id")

})

public class Employee {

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

    @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<TrackingEvent> trackingEvents = new ArrayList<>();

    @OneToMany(mappedBy = "employees", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Package> packages = new ArrayList<>();

    @OneToOne
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public void addPackage(Package package1) {
        this.packages.add(package1);
        package1.setEmployee(this);
    }

    public List<TrackingEvent> getTrackingEvents() {
        return trackingEvents;
    }

    public void addTrackingEvent(TrackingEvent trackingEvent) {
        this.trackingEvents.add(trackingEvent);
    }

    public List<Payment> getPayments() {
        return Payments;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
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

            System.out.println("Employees Loaded Succesfulyy!!");
        } catch (Exception ex) {

            System.out.println("You're Stupid for not expecting this: " + ex.getMessage());
            System.out.println("I'm in Employee ReadFile btw");
        }

        return employees;
    }

    public static void AssignSupervisors(String PathCsv, List<Employee> employees) {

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

            System.out.println("Supervisor was Assigned Succesfulyy!!");
        } catch (Exception e) {
            System.out.println("I'm waiting for u in Employee.AssignSupervisor " + e.getMessage());
        }

    }

    public void DeleteEmployee(EntityManagerFactory emf, Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            Employee e = em.find(Employee.class, id);
            System.out.println("Deleting Employee " + e.getName());
            em.remove(e);
            em.getTransaction().commit();
            System.out.println("Employee " + e.getName() + "was Deleted Succesfully");

        } catch (Exception e) {

            System.out.println(e.getMessage());

            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

        } finally {
            em.close();
        }
    }

    public static void AssignBranchs(String PathCsv, List<Employee> employees, List<Branch> branchs) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[11].isBlank()) {

                    int employeeId = Integer.parseInt(arr[0]);
                    int branchId = Integer.parseInt(arr[11]);

                    employees.get(employeeId - 1).setBranch(branchs.get(branchId - 1));
                }
                line = br.readLine();
            }
            System.out.println("All Employees now work in a branch");
        } catch (Exception e) {
            System.out.println("Employee.Assisgn branch has failed miserably : " + e.getMessage());
        }
    }

    public static void AssignPayments(String PathCSV, List<Employee> employees, List<Payment> payments) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCSV))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[8].isBlank()) {

                    int employeeId = Integer.parseInt(arr[8]);
                    int paymentId = Integer.parseInt(arr[0]);

                    employees.get(employeeId - 1).setPayments(payments.get(paymentId - 1));
                }

                line = br.readLine();
            }

            System.out.println("All payments are added to an EMployee");
        } catch (Exception e) {
            System.out.println("I cant find another insult so come in Employee.assignPayments " + e.getMessage());
        }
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
