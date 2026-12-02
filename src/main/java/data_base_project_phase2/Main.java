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

        // TestEmployee(employees);
        // TestService(services);
        // TestPayment(payments);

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

        Employee a = employees.get(100);
        System.out.print(a.getEmployeeID() + ",");
        System.out.print(a.getName() + ",");
        System.out.print(a.getTotalSalary() + ",");
        System.out.print(a.getEmail() + ",");
        System.out.print(a.getDateOfBirth() + ",");
        System.out.print(a.getNationalID() + ",");
        System.out.print(a.getLicenseNumber() + ",");
        System.out.println(a.getDepartement().getDepartmentName());

        for (EmployeePhone s : a.getPhones()) {
            System.out.print(s.getEmployeePhone() + ",");
        }

        System.out.println(a.getSupervisor().getName());

    }

    static void TestService(List<Service> services) {

        Service s = services.get(0);

        System.out.print(s.getServiceId() + ",");
        System.out.print(s.getServiceName() + ",");
        System.out.print(s.getCategory() + ",");
        System.out.print(s.getDeliverySpeed() + ",");
        System.out.print(s.getDescription() + ",");
        System.out.println(s.isInsuranceIncluded());

    }

    static void TestPayment(List<Payment> payments) {

        Payment p = payments.get(0);

        System.out.print(p.getPaymentId() + ",");
        System.out.print(p.getPaymentStatus() + ",");
        System.out.print(p.getPaymentDate() + ",");
        System.out.print(p.getPaymentMethod() + ",");
        System.out.print(p.getBaseAmount() + ",");
        System.out.print(p.getDiscountAmount() + ",");
        System.out.println(p.getEmployee().getEmployeeID());
    }
}