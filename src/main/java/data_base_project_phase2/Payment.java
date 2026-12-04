package data_base_project_phase2;

import jakarta.persistence.*;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "payment", indexes = { @Index(name = "idx_payment_employee", columnList = "employee_id"),
        @Index(name = "idx_payment_package", columnList = "package_id")
})

public class Payment {
    @Id
    @Column(name = "payment_id")
    private Integer paymentId;

    @Column(name = "payment_status", nullable = false, length = 50)
    private String paymentStatus;

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    @Column(name = "payment_method", length = 50)
    private String paymentMethod;

    @Column(name = "base_amount", precision = 10, scale = 2, nullable = false)
    private double baseAmount;
    @Column(name = "discount_amount", precision = 10, scale = 2, nullable = false)
    private double discountAmount;

    @Column(name = "total_amount", precision = 10, scale = 2, insertable = false, updatable = false)
    private double totalAmount;

    @OneToOne(mappedBy = "package", cascade = CascadeType.ALL, orphanRemoval = true)
    private Package package1;

    // relations

    // TODO : uncomment when Class Customer is Created

    // @ManyToOne
    // @JoinColumn(name = "customer_id", nullable = false)
    // private Customer customer;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    // getters

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return this.employee;
    }

    public Integer getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Integer paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(int day, int month, int year) {
        this.paymentDate = LocalDate.of(year, month, day);
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public void setBaseAmount(double baseAmount) {
        this.baseAmount = baseAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // TODO : Uncomment when Class Customer is Created

    // public customer getCustomer() { return Customer; }
    // public void setCustomer(customer Customer) { this.Customer = Customer; }

    public Package getPackage() {
        return package1;
    }

    public void setPackage(Package package1) {
        this.package1 = package1;
    }

    public static List<Payment> ReadPaymentFromCSV(String CSVPath) {

        List<Payment> payments = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                Payment p = new Payment();

                String[] l = line.split(",");

                int id = Integer.parseInt(l[0]);
                p.setPaymentId(id);

                String paymentStatus = l[1];
                p.setPaymentStatus(paymentStatus);

                if (!l[2].isBlank()) {
                    String[] d = l[2].split("/");
                    int month = Integer.parseInt(d[0]);
                    int day = Integer.parseInt(d[1]);
                    int year = Integer.parseInt(d[2]);
                    p.setPaymentDate(day, month, year);
                }

                String paymentMethod = l[3];
                p.setPaymentMethod(paymentMethod);

                if (!l[4].isBlank())
                    p.setBaseAmount(Double.parseDouble(l[4]));
                if (!l[5].isBlank())
                    p.setDiscountAmount(Double.parseDouble(l[5]));

                // TODO : Set Customer in a diff function after Loading them,
                // Waiting for the classes to be created

                payments.add(p);

                line = br.readLine();

            }
            System.out.println("Payments Loaded Succesfulyy!!");

        } catch (Exception ex) {
            System.out.println("I'm in Payment ReadFromFile, come find me ;) " + ex.getMessage());
        }

        return payments;
    }

    public static void AssignEmployees(String PahtCsv, List<Employee> employees, List<Payment> payments) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int employeeid = Integer.parseInt(s[8]);
                int paymentid = Integer.parseInt(s[0]);

                payments.get(paymentid - 1).setEmployee(employees.get(employeeid - 1));

                line = br.readLine();
            }
            System.out.println("an Employee was Assigned for a Payment Loaded Succesfulyy!!");

        } catch (Exception e) {

            System.out.println("I'm in payment => Assign Employye, come find me :D " + e.getMessage());
        }

    }

    public static void AddPackage(String PahtCsv, List<Package> packages, List<Payment> payments) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int packageid = Integer.parseInt(s[7]);
                int paymentid = Integer.parseInt(s[0]);

                payments.get(paymentid - 1).setPackage(packages.get(packageid - 1));

                line = br.readLine();
            }
            System.out.println("a Payment was paid for Package");

        } catch (Exception e) {

            System.out.println("I'm in payment => Assign Package , ur welcome " + e.getMessage());
        }

    }

}