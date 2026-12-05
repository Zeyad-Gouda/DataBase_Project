package data_base_project_phase2;

import jakarta.persistence.*;
import java.util.List;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @Column(name = "customer_id")
    private int customerID;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(nullable = false, unique = true, length = 80)
    private String email;

    @ElementCollection
    @CollectionTable(name = "customer_phone", joinColumns = @JoinColumn(name = "customer_id"), uniqueConstraints = @UniqueConstraint(columnNames = {
            "customer_id",
            "phone_number" }), indexes = @Index(name = "idx_customer_phone_customer", columnList = "customer_id"))
    @Column(name = "phone_number", nullable = false, length = 30)
    private List<String> phoneNumbers = new ArrayList<>();

    @Column(nullable = false, length = 100)
    private String street;

    @Column(nullable = false, length = 50)
    private String city;

    @Column(nullable = false, length = 50)
    private String governorate;

    @Column(name = "postal_code", nullable = false, length = 20)
    private String postalCode;

    // relationships
    @OneToMany(mappedBy = "customer")
    private List<Payment> payments = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Package> packages = new ArrayList<>();

    // Getters & Setters

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<String> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void addPhoneNumber(String phoneNumber) {
        this.phoneNumbers.add(phoneNumber);
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getGovernorate() {
        return governorate;
    }

    public void setGovernorate(String governorate) {
        this.governorate = governorate;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(Payment payment) {
        this.payments.add(payment);
    }

    public List<Package> getPackages() {
        return packages;
    }

    public void setPackages(Package package1) {
        this.packages.add(package1);
    }

    public static List<Customer> ReadPackageFromCSV(String CustomerPath) {

        List<Customer> customers = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CustomerPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");
                Customer customer = new Customer();

                int id = Integer.parseInt(s[0]);
                customer.setCustomerID(id);

                String firstName = s[1];
                String LastName = s[2];
                customer.setFirstName(firstName);
                customer.setLastName(LastName);

                String email = s[3];
                customer.setEmail(email);

                String street = s[4];
                customer.setStreet(street);

                String city = s[5];
                customer.setCity(city);

                customer.setGovernorate(s[6]);

                String postalCode = s[7];
                customer.setPostalCode(postalCode);

                customers.add(customer);

                line = br.readLine();
            }
            System.out.println("We have somre Customers to Pay :! ");

        } catch (Exception ex) {
            System.out.println("All Customers Abandoned us :( " + ex.getMessage());
        }

        return customers;
    }

    public static void ReadCustomersPhoneNo(String CsvPath, List<Customer> customers) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(CsvPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String s[] = line.split(",");
                int customerId = Integer.parseInt(s[0]);
                String phoneNo = s[1];
                customers.get(customerId - 1).addPhoneNumber(phoneNo);
                line = br.readLine();
            }
            System.out.println("You can call Customers now >> however WhatsApp is enough");
        } catch (Exception e) {
            System.out.println("Customers didn't allow you to get their phone number " + e.getMessage());
        }
    }

    public static void AssignPayment(String PathCsv, List<Customer> customers, List<Payment> payments) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                if (!s[6].isBlank()) {

                    int paymentId = Integer.parseInt(s[0]);
                    int customerId = Integer.parseInt(s[6]);

                    customers.get(customerId - 1).setPayments(payments.get(paymentId - 1));
                    payments.get(paymentId - 1).setCustomer(customers.get(customerId - 1));
                }

                line = br.readLine();
            }
            System.out.println("Customers Paied us MONEY $$ <3");

        } catch (Exception e) {

            System.out.println("Customer can't payMoney :x " + e.getMessage());
        }
    }

    public static void AssignPackage(String PathCsv, List<Customer> customers, List<Package> packages) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                if (10 < s.length && !s[10].isBlank()) {

                    int paymentId = Integer.parseInt(s[0]);
                    int customerId = Integer.parseInt(s[10]);

                    customers.get(customerId - 1).setPackages(packages.get(paymentId - 1));
                    packages.get(paymentId - 1).setCustomer(customers.get(customerId - 1));
                }
                line = br.readLine();
            }
            System.out.println("Customers orederd a package <3");

        } catch (Exception e) {

            System.out.println("Customer can't order a package :x " + e.getMessage());
        }
    }
}