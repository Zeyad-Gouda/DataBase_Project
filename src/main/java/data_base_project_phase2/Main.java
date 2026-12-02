package data_base_project_phase2;

import java.util.List;
// import jakarta.persistence.EntityManager;
// import jakarta.persistence.EntityManagerFactory;
// import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        // EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU");

        System.out.println("Started ");

        String DepartmentPath = "csv\\department.csv";
        String EmplyeePath = "csv\\employee.csv";
        String EmployeePhonePath = "csv\\employee_phone.csv";
        String ServicePath = "csv\\service.csv";
        String PaymentPath = "csv\\payment.csv";

        List<Department> departments = Department.ReadAllDepartments(DepartmentPath);
        System.out.println("dep");

        List<Employee> employees = Employee.ReadEmployeesFromCSV(EmplyeePath, departments);
        System.out.println("emp");

        List<EmployeePhone> employeePhones = EmployeePhone.ReadEmployeesPhonesFromCSV(EmployeePhonePath, employees);
        System.out.println("ephone");

        List<Service> services = Service.ReadServiceFromCSV(ServicePath);
        System.out.println("Service Read succesfully ");

        List<Payment> payments = Payment.ReadPaymentFromCSV(PaymentPath);
        System.out.println("Payments Loaded !!! ");

        Department.AssignManager(DepartmentPath, departments, employees);
        System.out.println("Department now has Manager");

        Employee.AssignSupervisor(EmplyeePath, employees);
        System.out.println("Employee now has supervisor");

        Payment.AssignEmployee(PaymentPath, employees, payments);
        System.out.println("Payment has an employee assigned ");

        TestEmployee(employees);
        TestService(services);
        TestPayment(payments);

        // EntityManager em = emf.createEntityManager();

        // try {
        // em.getTransaction().begin();

        // for (Department d : departments)
        // em.persist(d);

        // for (Employee e : employees)
        // em.persist(e);

        // for (EmployeePhone p : employeePhones)
        // em.persist(p);

        // for (Service s : services)
        // em.persist(s);

        // for (Payment p : payments)
        // em.persist(p);

        // em.getTransaction().commit();

        // } catch (Exception ex) {

        // System.out.println(ex.getMessage());

        // if (em.getTransaction().isActive())
        // em.getTransaction().rollback();

        // } finally {
        // em.close();
        // }
    }

    static void TestEmployee(List<Employee> employees) {

        Employee a = employees.get(1);
        System.out.println();
        System.out.println("Employee\n");
        System.out.println("ID\t\t" + a.getEmployeeID());
        System.out.println("Name\t\t" + a.getName());
        System.out.println("Salary\t\t" + a.getTotalSalary());
        System.out.println("Email\t\t" + a.getEmail());
        System.out.println("DateOfBirt\t" + a.getDateOfBirth());
        System.out.println("NationalID\t" + a.getNationalID());
        System.out.println("LicenseNumber\t" + a.getLicenseNumber());
        System.out.println("Department\t" + a.getDepartement().getDepartmentName());

        for (EmployeePhone s : a.getPhones()) {
            System.out.println("PhoneNumber\t" + s.getEmployeePhone());
        }
        if (a.getSupervisor() != null)
            System.out.println("Supervisor\t" + a.getSupervisor().getName());

        System.out.println();
    }

    static void TestService(List<Service> services) {

        Service s = services.get(0);
        System.out.println("Service\n");
        System.out.println("ID\t\t\t" + s.getServiceId());
        System.out.println("ServiceName\t\t" + s.getServiceName());
        System.out.println("ServiceCategory\t\t" + s.getCategory());
        System.out.println("DeliverySpeed\t\t" + s.getDeliverySpeed());
        System.out.println("Service Description :   " + s.getDescription());
        System.out.println("InsuranceIncluded ?     " + s.isInsuranceIncluded());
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
        System.out.println("Employee Proccessing\t" + p.getEmployee().getEmployeeID());
        System.out.println();
    }
}