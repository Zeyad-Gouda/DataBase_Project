package data_base_project_phase2;

import java.util.List;
import java.util.Scanner;
import java.util.Map;
import java.nio.file.Path;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        System.out.println("Started ");

        String pass = System.getenv("DB_PASSWORD");

        if (pass == null) {

            System.out.println("Set the DB_PASSWORD environment variable first");
            System.out.println();
            System.out.println("if you wanna test hibernate");
            System.out.println(
                    "set DB_PASSWORD (same as Postgres password) : $env:DB_PASSWORD=\"your_password_here\"");
            System.out.println();
            System.out.println("if you wanna test Flyway [a migration tool]");
            System.out.println(
                    "1- set FLYWAY_PASSWORD (same as Postgres password) : $env:FLYWAY_PASSWORD=\"your_password_here\"");
            System.out.println("2- Run this : mvn flyway:migrate");
            System.out.println();

            System.out.println(
                    "Make sure the DB you create has the same name in persistence.xml : \"project_database_phase2\"");
            System.out.println();
            System.out.println(
                    "Make sure the admin of Postgres is named \"postgres\" : if not the go change it in the persistence.xml");

            return;
        }

        Scanner input = new Scanner(System.in);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU",
                Map.of("jakarta.persistence.jdbc.password", pass));

        // TODO:_UNCOMMETN_if_this_is_the_first_time_you_open_this_to_Load_Data_into_DATABASE;
        // PutDataInDB_forTheFirstTime_ONLY(input, pass, emf);

        // LOADING DATA FROM DATABASE
        // DO NOT UNCOMMENT UNLESS YOU ALREADY FILLED DB WITH DATA
        // TODO : Uncomment If you Wanna load Data From DATABASE

        // EntityManager em = emf.createEntityManager();
        // List<Employee> employees = em
        // .createQuery("select e from Employee e order by e.EmployeeID",
        // Employee.class)
        // .getResultList();
        // List<Customer> customers = em
        // .createQuery("select c from Customer c order by c.customerID",
        // Customer.class)
        // .getResultList();
        // List<Branch> branchs = em
        // .createQuery("select b from Branch b order by b.BranchID", Branch.class)
        // .getResultList();
        // List<Department> departments = em
        // .createQuery("select d from Department d order by d.DepartmentID",
        // Department.class)
        // .getResultList();
        // List<Package> packages = em
        // .createQuery("select p from Package p order by p.package_id", Package.class)
        // .getResultList();
        // List<Payment> payments = em
        // .createQuery("select p from Payment p order by p.paymentId", Payment.class)
        // .getResultList();
        // List<Service> services = em
        // .createQuery("select s from Service s order by s.serviceId", Service.class)
        // .getResultList();
        // List<TrackingEvent> trackingEvents = em
        // .createQuery("select e from TrackingEvent e order by e.eventId",
        // TrackingEvent.class)
        // .getResultList();
        // List<Vehicle> vehicles = em
        // .createQuery("select v from Vehicle v order by v.vehicleId", Vehicle.class)
        // .getResultList();
        // List<BranchPhone> branchPhones = em
        // .createQuery("select bp from BranchPhone bp order by bp.phoneID",
        // BranchPhone.class)
        // .getResultList();
        // List<EmployeePhone> employeePhones = em
        // .createQuery("select ep from EmployeePhone ep order by ep.phoneID",
        // EmployeePhone.class)
        // .getResultList();
        // List<BranchService> branchServices = em
        // .createQuery("select bs from BranchService bs order by bs.Id",
        // BranchService.class)
        // .getResultList();

        // TestEmployee(employees);
        // TestService(services);
        // TestPayment(payments);
        // TestBranch(branchs);
        // TestTrackingEvent(trackingEvents);
        // TestDepartment(departments);
        // TetsVehivles(vehicles);
        // Testpackage(packages);
        // TetsCustomer(customers);

        // Acess any thing through employee -> exept for customer
        // I won't do an edit function for customer cause this is too much work
        // I should probably get Paid for this don't you think

        // The whole [dataSeeding(for every class),update,delete] was written
        // and debugged by ZeyadGouda
        // Copyrights :)

        // TODO:_UnComment_if_You_wanna_Edit_or_Delete_Something_that_is_Related_to_Employee

        // Long id;

        // while (true) {

        // System.out.print("What is the ID of the Employee you wanna Access (1 -> 600)
        // : ");

        // try {

        // id = input.nextLong();

        // if (id >= 1 && id <= 600)
        // break;

        // } catch (Exception e) {
        // input.next();
        // }

        // System.out.println("You didn't enter a number between 1 and 600");
        // System.out.println("try again!\n");

        // }

        // System.out.println();
        // System.out.println("to UPDATE info about employee " + id + " Enter Update");
        // System.out.println();
        // System.out.println("to DELETE info from employee " + id + "Enter Delete");
        // System.out.println();
        // System.out.print("Your Choice : ");

        // while (true) {

        // String choice = input.next();

        // if (choice.toLowerCase().equals("update")) {

        // Employee.UpdateEmployee(emf, id, input);
        // break;

        // } else if (choice.toLowerCase().equals("delete")) {

        // Employee.DeleteEmployee(emf, id);
        // break;

        // } else {

        // System.out.println("Unknown Choice, Try Again");
        // }
        // }

        // em.close();
        // TODO: The Entity Manager is closed here

        emf.close();
        input.close();

    }

    public static void PutDataInDB_forTheFirstTime_ONLY(Scanner input, String pass, EntityManagerFactory emf) {

        // found the problem of having the path hard coded after trying to run the code
        // on macOS
        // paths there are named with a / and in windows it's a \\
        // so we used path of

        Path a = Path.of("csv", "department.csv");
        String DepartmentPath = a.toString();

        Path a2 = Path.of("csv", "employee.csv");
        String EmplyeePath = a2.toString();

        Path a3 = Path.of("csv", "employee_phone.csv");
        String EmployeePhonePath = a3.toString();

        Path a4 = Path.of("csv", "service.csv");
        String ServicePath = a4.toString();

        Path a5 = Path.of("csv", "payment.csv");
        String PaymentPath = a5.toString();

        Path a6 = Path.of("csv", "branch.csv");
        String BranchPath = a6.toString();

        Path a7 = Path.of("csv", "branch_phone.csv");
        String BranchPhonePath = a7.toString();

        Path a8 = Path.of("csv", "tracking_event.csv");
        String TrackingEventPath = a8.toString();

        Path a9 = Path.of("csv", "offered_at.csv");
        String BranchServicePath = a9.toString();

        Path a10 = Path.of("csv", "vehicle.csv");
        String VehiclePath = a10.toString();

        Path a11 = Path.of("csv", "package.csv");
        String Packagepath = a11.toString();

        Path a12 = Path.of("csv", "customer.csv");
        String CustomerPath = a12.toString();

        Path a13 = Path.of("csv", "customer_phone.csv");
        String CustomerPhonePath = a13.toString();

        List<Department> departments = Department.ReadAllDepartments(DepartmentPath);

        List<Employee> employees = Employee.ReadEmployeesFromCSV(EmplyeePath, departments);
        List<EmployeePhone> employeePhones = EmployeePhone.ReadEmployeesPhonesFromCSV(EmployeePhonePath, employees);

        List<Service> services = Service.ReadServiceFromCSV(ServicePath);

        List<Payment> payments = Payment.ReadPaymentFromCSV(PaymentPath);

        List<Branch> branchs = Branch.ReadBranchFromFile(BranchPath);
        List<BranchPhone> branchPhones = BranchPhone.ReadBranchsPhonesFromCSV(BranchPhonePath, branchs);

        List<TrackingEvent> trackingEvents = TrackingEvent.ReadBranchFromFile(TrackingEventPath);
        List<BranchService> branchServices = BranchService.ReadBrancServicesFromCSV(BranchServicePath, branchs,
                services);

        List<Vehicle> vehicles = Vehicle.ReadVehicleFromCSV(VehiclePath);

        List<Customer> customers = Customer.ReadPackageFromCSV(CustomerPath);

        List<Package> packages = Package.ReadPackageFromCSV(Packagepath);

        Employee.AssignBranchs(EmplyeePath, employees, branchs);
        Employee.AssignSupervisors(EmplyeePath, employees);
        Employee.AssignPayments(PaymentPath, employees, payments);

        Department.AssignManagers(DepartmentPath, departments, employees);
        Department.AssignBranchs(DepartmentPath, departments, branchs);

        Payment.AssignEmployees(PaymentPath, employees, payments);
        Payment.AddPackage(PaymentPath, packages, payments);

        Branch.AssignManagers(BranchPath, branchs, employees);

        TrackingEvent.AssignEmployees(TrackingEventPath, employees, trackingEvents);
        TrackingEvent.AssignBranches(TrackingEventPath, branchs, trackingEvents);

        Vehicle.AssignDrivers(VehiclePath, employees, vehicles);
        Vehicle.AssignBranch(VehiclePath, branchs, vehicles);

        TrackingEvent.AddPackage(TrackingEventPath, packages, trackingEvents);

        Customer.AssignPackage(Packagepath, customers, packages);
        Customer.AssignPayment(PaymentPath, customers, payments);
        Customer.ReadCustomersPhoneNo(CustomerPhonePath, customers);

        Package.AssignEveryThingCauseIamTiered(employees, vehicles, branchs, services, packages, Packagepath);

        TestEmployee(employees);
        TestService(services);
        TestPayment(payments);
        TestBranch(branchs);
        TestTrackingEvent(trackingEvents);
        TestDepartment(departments);
        TetsVehivles(vehicles);
        Testpackage(packages);
        TetsCustomer(customers);

        System.out.println("Continue to Add Data to DataBase? (yes/no)");

        String x = input.next();

        while (true) {

            if (x.toLowerCase().equals("yes")) {
                break;
            } else if (x.toLowerCase().equals("no")) {
                return;
            } else {
                System.out.println("Unknown Input");
            }
        }

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();

            for (Service s : services)
                em.persist(s);
            for (Branch b : branchs)
                em.persist(b);
            for (BranchPhone b : branchPhones)
                em.persist(b);
            for (Department d : departments)
                em.persist(d);
            for (Employee e : employees)
                em.persist(e);
            for (EmployeePhone e : employeePhones)
                em.persist(e);
            for (Vehicle v : vehicles)
                em.persist(v);
            for (Customer c : customers)
                em.persist(c);
            for (BranchService b : branchServices)
                em.persist(b);
            for (Package p : packages)
                em.persist(p);
            for (Payment p : payments)
                em.persist(p);
            for (TrackingEvent t : trackingEvents)
                em.persist(t);

            em.getTransaction().commit();
            System.out.println("Data Loaded into DataBase Succesfully , Thank You Zeyad");

        } catch (Exception e) {

            System.out.println("Zeyad Doesn't Know how to code " + e.getMessage());
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

        } finally {
            em.close();
            emf.close();
        }
    }

    static void TestEmployee(List<Employee> employees) {

        Employee a = employees.get(0);
        System.out.println();
        System.out.println("Employee\n");
        System.out.println("ID\t\t" + a.getEmployeeID());
        System.out.println("Name\t\t" + a.getName());
        System.out.println("Salary\t\t" + a.getTotalSalary());
        System.out.println("Email\t\t" + a.getEmail());
        System.out.println("DateOfBirt\t" + a.getDateOfBirth());
        System.out.println("NationalID\t" + a.getNationalID());
        System.out.println("LicenseNumber\t" + a.getLicenseNumber());

        if (a.getSupervisor() != null) {
            System.out.println("Supervisor\t" + a.getSupervisor().getName());
        }

        if (a.getBranch() != null) {
            System.out.println("Branch\t\t" + a.getBranch().getBranchName());
        }

        if (a.getDepartement() != null) {
            System.out.println("Department\t" + a.getDepartement().getDepartmentName());
        }
        if (a.getPayments() != null) {

            System.out.print("Payments :\t");

            for (Payment p : a.getPayments()) {
                System.out.print(p.getPaymentId() + "\t");
            }
            System.out.println();
        }

        if (a.getPhones() != null) {

            System.out.print("Phone Numbers :  ");

            for (EmployeePhone s : a.getPhones()) {
                System.out.print(s.getEmployeePhone() + "\t");
            }

            System.out.println();
        }

        if (a.getPackages() != null) {

            System.out.print("Packages : \t\t");

            for (Package p : a.getPackages()) {
                System.out.print(p.getPackage_id() + "  ");
            }

            System.out.println();
        }

        if (a.getTrackingEvents() != null) {

            System.out.print("Events :\t\t");

            if (a.getTrackingEvents() != null && !(a.getTrackingEvents().isEmpty())) {
                for (TrackingEvent te : a.getTrackingEvents()) {
                    System.out.print(te.getEventId() + "  ");
                }
            }

        }

        System.out.println();
        System.out.println();

    }

    // DONE BY ZEYAD GOUDA :)

    static void TestService(List<Service> services) {

        Service s = services.get(4);
        System.out.println("Service\n");
        System.out.println("ID\t\t\t" + s.getServiceId());
        System.out.println("ServiceName\t\t" + s.getServiceName());
        System.out.println("ServiceCategory\t\t" + s.getCategory());
        System.out.println("DeliverySpeed\t\t" + s.getDeliverySpeed());
        System.out.println("Service Description :   " + s.getDescription());
        System.out.println("InsuranceIncluded ?     " + s.isInsuranceIncluded());

        if (s.getBranches() != null) {
            System.out.print("Branches : \t\t");
            for (BranchService branch : s.getBranches()) {
                System.out.print(branch.getBranch().getBranchName() + "\t");
            }
            System.out.println();
        }

        if (s.getPackages() != null) {
            System.out.print("Packages : \t\t");

            for (Package p : s.getPackages()) {
                System.out.print(p.getPackage_id() + "  ");
            }
            System.out.println();
        }

        System.out.println();
    }

    static void TestPayment(List<Payment> payments) {

        Payment p = payments.get(0);
        System.out.println("Payment\n");
        System.out.println("ID\t\t\t" + p.getPaymentId());
        System.out.println("Status\t\t\t" + p.getPaymentStatus());
        System.out.println("Date\t\t\t" + p.getPaymentDate());
        System.out.println("Method\t\t\t" + p.getPaymentMethod());
        System.out.println("BaseAmount\t\t" + p.getBaseAmount());
        System.out.println("DiscountAmount\t\t" + p.getDiscountAmount());
        if (p.getCustomer() != null) {
            String name = p.getCustomer().getFirstName() + " " + p.getCustomer().getLastName();
            System.out.println("Customr\t\t" + name);
        }
        if (p.getPackage() != null)
            System.out.println("Package\t\t\t" + p.getPackage().getPackage_id());
        if (p.getEmployee() != null)
            System.out.println("Employee Proccessing\t" + p.getEmployee().getName());
        System.out.println();
    }

    static void TestBranch(List<Branch> branchs) {

        Branch b = branchs.get(0);

        System.out.println("Branch\n");
        System.out.println("ID\t\t\t" + b.getBranchID());
        System.out.println("Name\t\t\t" + b.getBranchName());
        System.out.println("Opening Hours\t\t" + b.getOpeningHours());
        System.out.println("Street\t\t\t" + b.getBranchStreet());
        System.out.println("City\t\t\t" + b.getBranchCity());
        System.out.println("Postal Code\t\t" + b.getPostalCode());
        System.out.println("email\t\t\t" + b.getBranchEmail());
        System.out.println("Manager\t\t\t" + b.getManager().getName());
        System.out.print("Branch Phones :\t\t");
        if (b.getBranchPhoneNumbers() != null) {
            for (BranchPhone bp : b.getBranchPhoneNumbers()) {
                System.out.print(bp.getPhoneNumber() + "\t");
            }
            System.out.println();
        }
        if (b.getServices() != null) {
            System.out.println("Services : \t\t");
            for (BranchService service : b.getServices()) {
                System.out.print(service.getService().getServiceName() + "\t");
            }
        }
        System.out.println();
        if (b.getPackages() != null) {

            System.out.print("Packages : \t");

            for (Package p : b.getPackages()) {
                System.out.print(p.getPackage_id() + "  ");
            }

            System.out.println();
        }
        System.out.println();
    }

    static void TestTrackingEvent(List<TrackingEvent> trackingEvents) {

        TrackingEvent trackingEvent = trackingEvents.get(0);

        System.out.println("Tracking Event");
        System.out.println();
        System.out.println("ID\t\t" + trackingEvent.getEventId());
        if (trackingEvent.getEmployee() != null)
            System.out.println("Employee\t" + trackingEvent.getEmployee().getName());
        if (trackingEvent.getBranch() != null)
            System.out.println("Branch\t\t" + trackingEvent.getBranch().getBranchName());
        System.out.println("Status\t\t" + trackingEvent.getEventstatus());
        System.out.println("Location\t" + trackingEvent.getLocation());
        System.out.println("Date\t\t" + trackingEvent.getEventdate());
        System.out.println("From\t\t" + trackingEvent.getStartTime());
        System.out.println("TO\t\t" + trackingEvent.getEndTime());
        System.out.println("NOTES\t\t" + trackingEvent.getNotes());
        if (trackingEvent.getPackage() != null)
            System.out.print("Packages\t\t" + trackingEvent.getPackage().getPackage_id());
        System.out.println();
        System.out.println();
    }

    static void TestDepartment(List<Department> departments) {

        Department d = departments.get(0);
        System.out.println("Departments");
        System.out.println();
        System.out.println("ID\t\t" + d.getDepartmentID());
        System.out.println("Name\t\t" + d.getDepartmentName());
        if (d.getManager() != null)
            System.out.println("Manager\t\t" + d.getManager().getName());
        if (d.getBranch() != null)
            System.out.println("Branch\t\t" + d.getBranch().getBranchName());
        if (d.getEmployees() != null) {
            System.out.println("Employees in Department :");
            for (Employee e : d.getEmployees()) {
                System.out.print(e.getName() + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void TetsVehivles(List<Vehicle> vehicles) {

        Vehicle vehicle = vehicles.get(119);

        System.out.println("Cars");
        System.out.println();
        System.out.println("ID\t\t" + vehicle.getVehicleId());
        System.out.println("plate\t\t" + vehicle.getPlateNumber());
        System.out.println("tyoe\t\t" + vehicle.getVehicleType());
        System.out.println("Model\t\t" + vehicle.getVehicleType());
        System.out.println("status\t\t" + vehicle.getVehicleStatus());
        System.out.println("Capacity\t" + vehicle.getCapacityWeight());

        if (vehicle.getBranch() != null)
            System.out.println("Branch\t\t" + vehicle.getBranch().getBranchName());
        if (vehicle.getEmployee() != null)
            System.out.println("curDriver\t" + vehicle.getEmployee().getName());
        if (vehicle.getPackages() != null) {
            System.out.print("Packages : \t\t");
            for (Package p : vehicle.getPackages()) {
                System.out.print(p.getPackage_id() + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void Testpackage(List<Package> packages) {

        System.out.println("Package");
        System.out.println();

        Package p = packages.get(0);

        System.out.println("ID\t\t" + p.getPackage_id());
        System.out.println("Tracking No.\t" + p.getPackage_tracking_number());
        System.out.println("weight\t\t" + p.getPackage_weight());
        System.out.println("type\t\t" + p.getPackage_type());
        System.out.println("Price\t\t" + p.getPackage_price());
        System.out.println("status\t\t" + p.getPackage_status());
        System.out.println("shipping date\t" + p.getPackage_shipping_date());
        System.out.println("arrival date\t" + p.getPackage_estimated_date());
        if (p.getService() != null)
            System.out.println("service\t\t" + p.getService().getServiceName());
        if (p.getEmployee() != null)
            System.out.println("employee\t" + p.getEmployee().getName());
        if (p.getVehicle() != null)
            System.out.println("Vehicle\t\t" + p.getVehicle().getVehicleType());
        if (p.getBranch() != null)
            System.out.println("Bracnh\t\t" + p.getBranch().getBranchName());
        System.out.println();
        if (p.getCustomer() != null) {
            String name = p.getCustomer().getFirstName() + " " + p.getCustomer().getLastName();
            System.out.println("Customer : " + name);
        }
        System.out.println();
        System.out.println();
    }

    public static void TetsCustomer(List<Customer> customers) {

        Customer c = customers.get(0);

        System.out.println("Customer");
        System.out.println();
        System.out.println("ID\t\t" + c.getCustomerID());
        System.out.println("Name\t\t" + c.getFirstName() + " " + c.getLastName());
        System.out.println("Email\t\t" + c.getEmail());
        System.out.println("Street\t\t" + c.getStreet());
        System.out.println("city\t\t" + c.getCity());
        System.out.println("Govenorate\t" + c.getGovernorate());
        System.out.println("PostalCode\t" + c.getPostalCode());
        System.out.println("Phone :");
        for (String p : c.getPhoneNumbers()) {
            System.out.print(p + "\t");
        }
        System.out.println();
        System.out.println("Packages : ");
        for (Package p : c.getPackages()) {
            System.out.print(p.getPackage_id() + "\t");
        }
        System.out.println();
        System.out.println("Payments : ");
        for (Payment p : c.getPayments()) {
            System.out.print(p.getPaymentId() + "\t");
        }
        System.out.println();
        System.out.println();
    }

}