package data_base_project_phase2;

import jakarta.persistence.*;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "package")
  
public class Package {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "package_id")
    private Integer package_id;

    @Column(name = "package_tracking_number", nullable = false, unique = true)
    private Integer package_tracking_number;

    @Column(name = "package_weight", precision = 10, scale = 2, nullable = false)
    private BigDecimal package_weight;

    @Column(name = "package_dimensions", length = 50)
    private String package_dimensions;

    @Column(name = "package_type", length = 50, nullable = false)
    private String package_type;

    @Column(name = "package_price", precision = 10, scale = 2)
    private BigDecimal package_price;

    @Column(name = "package_status", length = 50, nullable = false)
    private String package_status = "Created";

    @Column(name = "package_shipping_date")
    private LocalDate package_shipping_date;

    @Column(name = "package_estimated_date")
    private LocalDate package_estimated_date;

  ///package relations 

    @ManyToOne
    @JoinColumn(name = "customer_id" , nullable = false )
    private Customer customer_id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee_id;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle_id;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch_id;

    @ManyToOne
    @JoinColumn(name = "service_id" , nullable = false)
    private Service service_id;

    @OneToMany(mappedBy = "package_id", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tracking_event> trackingEvents = new ArrayList<>();

    @OneToOne(mappedBy = "package_id", cascade = CascadeType.ALL, orphanRemoval = true)
    private Payment payment;

  ////getter and setter

    public Package() {
    }

    public Integer getPackage_id() {
        return package_id;
    }

    public void setPackage_id(Integer package_id) {
        this.package_id = package_id;
    }

    public Integer getPackage_tracking_number() {
        return package_tracking_number;
    }

    public void setPackage_tracking_number(Integer package_tracking_number) {
        this.package_tracking_number = package_tracking_number;
    }

    public BigDecimal getPackage_weight() {
        return package_weight;
    }

    public void setPackage_weight(BigDecimal package_weight) {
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

    public BigDecimal getPackage_price() {
        return package_price;
    }

    public void setPackage_price(BigDecimal package_price) {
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

    public void setPackage_shipping_date(LocalDate package_shipping_date) {
        this.package_shipping_date = package_shipping_date;
    }

    public LocalDate getPackage_estimated_date() {
        return package_estimated_date;
    }

    public void setPackage_estimated_date(LocalDate package_estimated_date) {
        this.package_estimated_date = package_estimated_date;
    }

    public Customer getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(Customer customer_id) {
        this.customer_id = customer_id;
    }

    public Employee getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(Employee employee_id) {
        this.employee_id = employee_id;
    }

    public Vehicle getVehicle_id() {
        return vehicle_id;
    }

    public void setVehicle_id(Vehicle vehicle_id) {
        this.vehicle_id = vehicle_id;
    }

    public Branch getBranch_id() {
        return branch_id;
    }

    public void setBranch_id(Branch branch_id) {
        this.branch_id = branch_id;
    }

    public Service getService_id() {
        return service_id;
    }

    public void setService_id(Service service_id) {
        this.service_id = service_id;
    }

    public List<Tracking_event> getTrackingEvents() {
        return trackingEvents;
    }

    public void setTrackingEvents(List<Tracking_event> trackingEvents) {
        this.trackingEvents = trackingEvents;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
}

////relations in other classes 

 
/// in Tracking event class
//@ManyToOne
//@JoinColumn(name = "package_id")
//private Package package_id;

//in Payment class 
//@OneToOne
//@JoinColumn(name = "package_id")
//private package package_id;



