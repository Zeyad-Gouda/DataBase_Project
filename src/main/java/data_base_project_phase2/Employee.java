package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import jakarta.persistence.*;
import java.nio.file.Path;
import java.time.LocalDate;

@Entity
@Table(name = "employees", indexes = {
        @Index(name = "idx_employee_department", columnList = "department_id"),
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department Department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supervisor_id")
    private Employee Supervisor;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmployeePhone> EmployeePhoneNumbers = new ArrayList<>();

    @OneToMany(mappedBy = "employee")
    private List<Payment> Payments = new ArrayList<>();

    @OneToMany(mappedBy = "employee")
    private List<TrackingEvent> trackingEvents = new ArrayList<>();

    @OneToMany(mappedBy = "employee")
    private List<Package> packages = new ArrayList<>();

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", unique = true)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY)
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

    public void addPayment(Payment payment) {
        this.Payments.add(payment);
    }

    public void setAllPayments(List<Payment> payments) {
        this.Payments = payments;
    }

    public void setAllEvents(List<TrackingEvent> events) {
        this.trackingEvents = events;
    }

    public void setAllPackages(List<Package> packages) {
        this.packages = packages;
    }

    public void setDepartment(Department d) {
        this.Department = d;
        if (d != null)
            d.getEmployees().add(this);
    }

    public void setAllPhones(List<EmployeePhone> epPhones) {
        this.EmployeePhoneNumbers = epPhones;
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

                    employees.get(employeeId - 1).addPayment(payments.get(paymentId - 1));
                }

                line = br.readLine();
            }

            System.out.println("All payments are added to an EMployee");
        } catch (Exception e) {
            System.out.println("I cant find another insult so come in Employee.assignPayments " + e.getMessage());
        }
    }

    public static void DeleteEmployee(EntityManagerFactory emf, Long id) {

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

    public void DeleteEmployeePhone(EntityManagerFactory emf, Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            EmployeePhone ep = em.find(EmployeePhone.class, id);
            System.out.println("Deleting Employee " + ep.getEmployeePhone());
            Employee e = ep.getEmployee();

            List<EmployeePhone> ephones = e.getPhones();

            for (EmployeePhone p : ephones) {
                if (p.equals(ep)) {
                    ephones.remove(p);
                    break;
                }
            }
            e.setAllPhones(ephones);
            em.remove(ep);
            em.getTransaction().commit();
            System.out.println("Employee " + ep.getEmployeePhone() + "was Deleted Succesfully");

        } catch (Exception e) {

            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            throw e;

        } finally {
            em.close();
        }
    }

    public void DeletePayment(EntityManagerFactory emf, int id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            Payment p = em.find(Payment.class, id);
            System.out.println("Deleting Payment " + p.getPaymentId());
            Employee e = p.getEmployee();

            List<Payment> pays = e.getPayments();

            for (Payment a : pays) {
                if (a.equals(p)) {
                    pays.remove(a);
                    break;
                }
            }
            e.setAllPayments(pays);
            em.remove(p);
            em.getTransaction().commit();
            System.out.println("Payment " + p.getPaymentId() + "was Deleted Succesfully");

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            throw e;

        } finally {
            em.close();
        }
    }

    public void DeleteEvent(EntityManagerFactory emf, Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            TrackingEvent p = em.find(TrackingEvent.class, id);
            System.out.println("Deleting Event " + p.getEventId());
            Employee e = p.getEmployee();

            List<TrackingEvent> events = e.getTrackingEvents();

            for (TrackingEvent a : events) {
                if (a.equals(p)) {
                    events.remove(a);
                    break;
                }
            }
            e.setAllEvents(events);
            em.remove(p);
            em.getTransaction().commit();
            System.out.println("Payment " + p.getEventId() + "was Deleted Succesfully");

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            throw e;

        } finally {
            em.close();
        }
    }

    public void DeletePackage(EntityManagerFactory emf, int id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            Package p = em.find(Package.class, id);
            System.out.println("Deleting Package " + p.getPackage_id());
            Employee e = p.getEmployee();

            List<Package> packages = e.getPackages();

            for (Package a : packages) {
                if (a.equals(p)) {
                    packages.remove(a);
                    break;
                }
            }
            e.setAllPackages(packages);
            em.remove(p);
            em.getTransaction().commit();
            System.out.println("Package " + p.getPackage_id() + "was Deleted Succesfully");

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            throw e;

        } finally {
            em.close();
        }
    }

    public void DeleteVehicle(EntityManagerFactory emf, Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            Vehicle p = em.find(Vehicle.class, id);
            System.out.println("Deleting Vehicle " + p.getVehicleId());
            Employee e = p.getEmployee();

            Vehicle vehicel = e.getVehicle();
            if (vehicel.getVehicleId().equals(id)) {
                e.setVehicle(null);
            }
            em.remove(p);
            em.getTransaction().commit();
            System.out.println("Vehicle " + p.getVehicleId() + "was Deleted Succesfully");

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            throw e;

        } finally {
            em.close();
        }
    }

    public static void UpdateEmployee(EntityManagerFactory emf, Long id, Scanner input) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            Employee e = em.find(Employee.class, id);
            String attribute;
            while (true) {
                System.out.println();
                System.out.println("THE LIST OF ATTRIBUTES TO CHOSE FROM : ");
                System.out.println();
                System.out.print("first_name, ");
                System.out.print("last_name, ");
                System.out.print("base_salary, ");
                System.out.print("bonus, ");
                System.out.print("email, ");
                System.out.print("license_number, ");
                System.out.print("date_of_birth, ");
                System.out.print("department, ");
                System.out.print("suprevisor, ");
                System.out.print("phone_number, ");
                System.out.print("payment, ");
                System.out.print("vehicle, ");
                System.out.print("tracking_event, ");
                System.out.print("package, ");
                System.out.print("branch }\n");
                System.out.println();
                System.out.print("What Attribute will you be Accessing : ");
                attribute = input.next();

                if (attribute.toLowerCase().equals("first_name")) {

                    System.out.println("Current first name : " + e.getFirstName());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the first name you want the Employee " + e.getEmployeeID() + " to have : ");
                            String name = input.next();
                            e.setFirstName(name);
                            e.setName(name, e.getLastName());
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;

                } else if (attribute.toLowerCase().equals("last_name")) {

                    System.out.println("Current last name : " + e.getLastName());
                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the last name you want the Employee " + e.getEmployeeID() + " to have : ");
                            String name = input.next();
                            e.setLastName(name);
                            e.setName(e.getFirstName(), name);
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("base_salary")) {

                    System.out.println("Current base salary : " + e.getBaseSalary());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the base salary you want the Employee " + e.getEmployeeID()
                                            + " to have : ");
                            Double base = input.nextDouble();
                            e.setBaseSalary(base);
                            e.setTotalSalary(base, e.getBonus());
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("bonus")) {

                    System.out.println("Current bonus : " + e.getBonus());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "How Much Bonus  do you want the Employee " + e.getEmployeeID() + " to have : ");
                            Double base = input.nextDouble();
                            e.setBonus(base);
                            e.setTotalSalary(e.getBaseSalary(), base);
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("email")) {

                    System.out.println("Current email : " + e.getEmail());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "Enter the new email you want the Employee " + e.getEmployeeID() + " to have : ");
                            String base = input.next();
                            e.setEmail(base);
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("license_number")) {
                    System.out.println("Current license number : " + e.getFirstName());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {

                            return;

                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "Enter new License No. you want the Employee " + e.getEmployeeID() + " to have : ");
                            String base = input.next();
                            e.setLicenseNumber(base);
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("date_of_birth")) {

                    System.out.println("Current date of Birth : " + e.getDateOfBirth());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {

                            return;

                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the new Birth Date you want the Employee " + e.getEmployeeID()
                                            + " to have \"DD MM YYYY\" : ");
                            int day = input.nextInt();
                            int month = input.nextInt();
                            int year = input.nextInt();
                            e.setDateOfBirth(day, month, year);

                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("department")) {

                    System.out.println("Current department : " + e.getDepartement().getDepartmentName());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {

                            return;

                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the new Department you want the Employee " + e.getEmployeeID()
                                            + " to work in : \"ID of Department\" ");
                            Long depId = input.nextLong();

                            try {
                                Department d = em.find(Department.class, depId);
                                if (d != null) {
                                    e.setDepartment(d);
                                    System.out.println(
                                            "Department of employee got updated with no skill issues this time");
                                } else
                                    System.out.println("NO Such Dep. Exists");
                            } catch (Exception ex) {
                                throw ex;
                            }

                            break;

                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;

                } else if (attribute.toLowerCase().equals("supervisor")) {

                    if (e.getSupervisor() == null) {
                        System.out.println("Employee " + e.getName() + "Does not have a Supervisor");
                        return;
                    }
                    System.out.println("Current manager : " + e.getSupervisor().getName());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            return;
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "Who is the new Supervisor " + e.getEmployeeID()
                                            + " to work in : \"ID of new Manager\" ");
                            Long depId = input.nextLong();
                            try {
                                Employee d = em.find(Employee.class, depId);
                                if (d != null) {
                                    e.setSupervisor(d);
                                    System.out
                                            .println("Manager of employee got updated with no skill issues this time");
                                } else
                                    System.out.println("No Manager has this ID");
                            } catch (Exception ex) {
                                throw ex;
                            }

                            break;

                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("phone_number")) {

                    System.out.println("Current Phone Numbers : ");
                    for (EmployeePhone ep : e.getPhones()) {
                        System.out.println(ep.getEmployeePhone());
                    }

                    while (true) {

                        System.out.println("1  : update an existing phone Number ");
                        System.out.println("2  : delete an existing phone Number");
                        System.out.println("3  : Add a new Phone Number");
                        System.out.println("-1 : Exit");

                        int choice = input.nextInt();

                        if (choice == -1) {
                            return;
                        }
                        if (choice == 1) {
                            while (true) {

                                System.out
                                        .print("Enter the phone Number of " + e.getName() + "That you wanna change : ");
                                String phone = input.next();
                                Long phoneId = Long.parseLong("0");

                                // nihahahahha => phoneid = 0 didn't work
                                // and I don't remember how to do *1LL in java

                                boolean isFound = false;
                                for (EmployeePhone p : e.getPhones()) {
                                    if (p.getEmployeePhone().equals(phone)) {
                                        phoneId = p.getPhoneId();
                                        isFound = true;
                                    }
                                }
                                if (isFound) {
                                    try {
                                        e.DeleteEmployeePhone(emf, phoneId);
                                        System.out.print("Enter the New Phone Number : ");
                                        String newPhone = input.next();
                                        EmployeePhone adding = new EmployeePhone();
                                        adding.setEmployee(e);
                                        adding.setEmployeePhone(newPhone);
                                        e.addPhone(adding);

                                    } catch (Exception ex) {
                                        throw ex;
                                    }
                                    break;
                                } else {
                                    System.out.println("Unknown Number");
                                }
                            }
                            break;
                        } else if (choice == 2) {

                            System.out.print("Enter the phone Number of " + e.getName() + "That you wanna Delete : ");
                            System.out.println("if you wanna exit Enter -1");
                            String phone = input.next();
                            if (phone.equals("-1")) {
                                return;
                            }
                            Long phoneId = Long.parseLong("0");

                            // nihahahahha => phoneid = 0 didn't work
                            // and I don't remember how to do *1LL in java

                            boolean isFound = false;
                            for (EmployeePhone p : e.getPhones()) {
                                if (p.getEmployeePhone().equals(phone)) {
                                    phoneId = p.getPhoneId();
                                    isFound = true;
                                }
                            }
                            if (isFound) {
                                try {
                                    e.DeleteEmployeePhone(emf, phoneId);
                                } catch (Exception ex) {
                                    throw ex;
                                }
                                break;
                            } else {
                                System.out.println("Unknown Number");
                            }
                            break;

                        } else if (choice == 3) {

                            System.out.print("Enter the phone Number of " + e.getName() + "That you wanna change : ");
                            System.out.println("To exit Enter -1");
                            String phone = input.next();
                            if (phone.equals("-1")) {
                                return;
                            }
                            try {
                                EmployeePhone adding = new EmployeePhone();
                                adding.setEmployee(e);
                                adding.setEmployeePhone(phone);
                                e.addPhone(adding);

                            } catch (Exception ex) {
                                throw ex;
                            }
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("payment")) {

                    System.out.println("Current payments that Employee : " + e.getName() + "is Respnsable for are : ");
                    for (Payment p : e.getPayments()) {
                        System.out.println(p.getPaymentId());
                    }

                    while (true) {

                        System.out.println("1 : delete a payment");
                        System.out.println("I won't let update or add a payment cause this is a lot of work");
                        System.out.println("to exit enter -1");
                        int agree = input.nextInt();
                        if (agree == -1) {
                            return;
                        }
                        if (agree == 1) {
                            System.out.print("Enter payment ID to delete : ");
                            int num = input.nextInt();
                            for (Payment x : e.getPayments()) {
                                if (x.getPaymentId().equals(num)) {
                                    e.DeletePayment(emf, num);
                                    break;
                                }
                            }
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("tracking_event")) {

                    System.out.println("Current events that Employee : " + e.getName() + "is Respnsable for are : ");
                    for (TrackingEvent p : e.getTrackingEvents()) {
                        System.out.println(p.getEventId());
                    }

                    while (true) {

                        System.out.println("1 : delete an Event");
                        System.out.println("I won't let update or add the event cause this is a lot of work");
                        System.out.println("to exit enter -1");
                        int agree = input.nextInt();
                        if (agree == -1) {
                            return;
                        }
                        if (agree == 1) {
                            System.out.print("Enter Event ID to delete : ");
                            Long num = input.nextLong();
                            for (TrackingEvent t : e.getTrackingEvents()) {
                                if (t.getEventId().equals(num)) {
                                    e.DeleteEvent(emf, num);
                                    break;
                                }
                            }
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("package")) {

                    System.out.println("Current packages that Employee : " + e.getName() + "is Respnsable for are : ");
                    for (Package p : e.getPackages()) {
                        System.out.println(p.getPackage_id());
                    }

                    while (true) {

                        System.out.println("1 : delete an Package");
                        System.out.println("I won't let update or add a package cause this is a lot of work");
                        System.out.println("to exit enter -1");
                        int agree = input.nextInt();
                        if (agree == -1) {
                            return;
                        }
                        if (agree == 1) {
                            System.out.print("Enter Package ID to delete : ");
                            int num = input.nextInt();
                            for (Package x : e.getPackages()) {
                                if (x.getPackage_id().equals(num))
                                    e.DeletePackage(emf, num);
                            }
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("vehicle")) {

                    System.out.println("Current Vehicle that Employee : " + e.getName() + "is Respnsable for is : ");
                    System.out.println(e.getVehicle().getVehicleId());

                    while (true) {

                        System.out.println("1 : delete an Vehicle");
                        System.out.println("I won't let update or add a Vehicle cause this is a lot of work");
                        System.out.println("to exit enter -1");
                        int agree = input.nextInt();
                        if (agree == -1) {
                            return;
                        }
                        if (agree == 1) {
                            System.out.print("Enter Vehicle ID to delete : ");
                            Long num = input.nextLong();
                            e.DeleteVehicle(emf, num);
                            break;
                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else if (attribute.toLowerCase().equals("branch")) {
                    System.out.println("Current branch : " + e.getBranch().getBranchName());

                    while (true) {

                        System.out.println("Do you wish to update it? (yes/no)");

                        String agree = input.next();

                        if (agree.toLowerCase().equals("no")) {
                            {
                                return;
                            }
                        } else if (agree.toLowerCase().equals("yes")) {
                            System.out.print(
                                    "What's the new Branch you want the Employee " + e.getEmployeeID()
                                            + " to work in : \"ID of Department\" ");
                            Long depId = input.nextLong();

                            try {
                                Branch d = em.find(Branch.class, depId);
                                if (d != null) {
                                    e.setBranch(d);
                                    System.out.println("Branch of employee got updated with no skill issues this time");
                                } else
                                    System.out.println("NO such Branch exists");
                            } catch (Exception ex) {
                                throw ex;
                            }
                            break;

                        } else {
                            System.out.println("UnKnown Input!!");
                        }
                    }
                    break;
                } else {
                    System.out.println("Unknown attribute of Employee");
                    System.out.println();
                }

            }

            em.getTransaction().commit();
            System.out.println("Employee " + e.getName() + " got his " + attribute + " Updated");

        } catch (

        Exception e) {

            System.out.println("I'm A single exception inside the Delete Employee Function");
            System.out.println(e.getMessage());
            System.out.println(e.getCause());
            System.out.println(e.getStackTrace());
            System.out.println("Exception all info has been laid to Zeyad ==> Good Luck Debbuging :)");

        } finally {

            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            em.close();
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
