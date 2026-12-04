package data_base_project_phase2;

import jakarta.persistence.*;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "package", indexes = {
        @Index(name = "idx_package_employee", columnList = "employee_id"),
        @Index(name = "idx_package_vehicle", columnList = "vehicle_id"),
        @Index(name = "idx_package_branch", columnList = "branch_id"),
        @Index(name = "idx_package_service", columnList = "service_id"),
        @Index(name = "idx_package_customer", columnList = "customer_id")
})

public class Package {

    @Id
    @Column(name = "package_id")
    private Integer package_id;

    @Column(name = "package_tracking_number", nullable = false, unique = true)
    private Long package_tracking_number;

    @Column(name = "package_weight", precision = 10, scale = 2, nullable = false)
    private Double package_weight;

    @Column(name = "package_dimensions", length = 50)
    private String package_dimensions;

    @Column(name = "package_type", length = 50, nullable = false)
    private String package_type;

    @Column(name = "package_price", precision = 10, scale = 2)
    private Double package_price;

    @Column(name = "package_status", length = 50, nullable = false)
    private String package_status = "Created";

    @Column(name = "package_shipping_date")
    private LocalDate package_shipping_date;

    @Column(name = "package_estimated_date")
    private LocalDate package_estimated_date;

    /// package relations

    // @ManyToOne
    // @JoinColumn(name = "customer_id" , nullable = false )
    // private Customer customer_id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @OneToMany(mappedBy = "package", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrackingEvent> trackingEvents = new ArrayList<>();

    @OneToOne(mappedBy = "package", cascade = CascadeType.ALL, orphanRemoval = true)
    private Payment payment;

    //// getter and setter

    public Integer getPackage_id() {
        return package_id;
    }

    public void setPackage_id(Integer package_id) {
        this.package_id = package_id;
    }

    public Long getPackage_tracking_number() {
        return package_tracking_number;
    }

    public void setPackage_tracking_number(Long package_tracking_number) {
        this.package_tracking_number = package_tracking_number;
    }

    public Double getPackage_weight() {
        return package_weight;
    }

    public void setPackage_weight(Double package_weight) {
        this.package_weight = package_weight;
    }

    public String getPackage_dimensions() {
        return package_dimensions;
    }

    public void setPackage_dimensions(String package_dimensions) {
        this.package_dimensions = package_dimensions;
    }

    public String getPackage_type() {
        return package_type;
    }

    public void setPackage_type(String package_type) {
        this.package_type = package_type;
    }

    public Double getPackage_price() {
        return package_price;
    }

    public void setPackage_price(Double package_price) {
        this.package_price = package_price;
    }

    public String getPackage_status() {
        return package_status;
    }

    public void setPackage_status(String package_status) {
        this.package_status = package_status;
    }

    public LocalDate getPackage_shipping_date() {
        return package_shipping_date;
    }

    public void setPackage_shipping_date(int year, int month, int day) {
        this.package_shipping_date = LocalDate.of(year, month, day);
    }

    public LocalDate getPackage_estimated_date() {
        return package_estimated_date;
    }

    public void setPackage_estimated_date(int year, int month, int day) {
        this.package_estimated_date = LocalDate.of(year, month, day);
    }

    // public Customer getCustomer() {
    // return customer;
    // }

    // public void setCustomer(Customer customer) {
    // this.customer = customer;
    // }
    // TODO : UnComment when Customer Created

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public List<TrackingEvent> getTrackingEvents() {
        return trackingEvents;
    }

    public void addTrackingEvent(TrackingEvent trackingEvent) {
        this.trackingEvents.add(trackingEvent);
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public static List<Package> ReadPackageFromCSV(String CSVPath) {

        List<Package> packages = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                Package package1 = new Package();

                String[] s = line.split(",");

                int id = Integer.parseInt(s[0]);
                package1.setPackage_id(id);

                Long trackingNumber = Long.parseLong(s[1]);
                package1.setPackage_tracking_number(trackingNumber);

                Double weight = Double.parseDouble(s[2]);
                package1.setPackage_weight(weight);

                String dimentions = s[3];
                package1.setPackage_dimensions(dimentions);

                String type = s[4];
                package1.setPackage_type(type);

                Double price = Double.parseDouble(s[5]);
                package1.setPackage_price(price);

                String status = s[6];
                package1.setPackage_status(status);

                String[] d = s[7].split("/");
                int year = Integer.parseInt(d[2]);
                int month = Integer.parseInt(d[0]);
                int day = Integer.parseInt(d[1]);
                package1.setPackage_shipping_date(year, month, day);

                String[] d2 = s[8].split("/");
                int year2 = Integer.parseInt(d2[2]);
                int month2 = Integer.parseInt(d2[0]);
                int day2 = Integer.parseInt(d2[1]);
                package1.setPackage_estimated_date(year2, month2, day2);

                // TODO : Customer

                packages.add(package1);

                line = br.readLine();
            }
            System.out.println("Got some packages to load off");

        } catch (Exception ex) {
            System.out.println("Packages were lost AKA we're broke " + ex.getMessage());
        }

        return packages;
    }

    public static void AssignEveryThingCauseIamTiered(List<Employee> employees, List<Vehicle> vehicles,
            List<Branch> branchs, List<Service> services, List<Package> packages, String PathCsv) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                int packageid = Integer.parseInt(s[0]);

                // TODO : Add Customer
                if (11 < s.length && !s[11].isBlank()) {
                    int employeeID = Integer.parseInt(s[11]);
                    employees.get(employeeID - 1).addPackage(packages.get(packageid - 1));
                    packages.get(packageid - 1).setEmployee(employees.get(employeeID - 1));
                }
                if (12 < s.length && !s[12].isBlank()) {
                    int vehicleid = Integer.parseInt(s[12]);
                    packages.get(packageid - 1).setVehicle(vehicles.get(vehicleid - 1));
                    vehicles.get(vehicleid - 1).addPackage(packages.get(packageid - 1));
                }
                if (9 < s.length && !s[9].isBlank()) {
                    int serviceId = Integer.parseInt(s[9]);
                    packages.get(packageid - 1).setService(services.get(serviceId - 1));
                    services.get(serviceId - 1).addPackage(packages.get(packageid - 1));
                }

                if (13 < s.length && !s[13].isBlank()) {
                    int branchid = Integer.parseInt(s[13]);
                    branchs.get(branchid - 1).addPackage(packages.get(packageid - 1));
                    packages.get(packageid - 1).setBranch(branchs.get(branchid - 1));
                }

                line = br.readLine();
            }

            System.out.println("Every thing is Assigned to package and vice vesca barca");

        } catch (Exception e) {

            System.out.println(
                    "something failed in package cause of (sleep issues InstanceOf ZeyadGouda)" + e.getMessage());
        }

    }

}