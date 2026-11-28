package data_base_project_phase2;

import java.util.Vector;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")

public class Employee {

    // ======================= Generated Here =====================
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private int[] DateOfBirth = new int[3];

    // ========= Passed From another Class =================

    @Column(name = "vehicle_id", unique = true)
    private Long VehicleID;

    @Column(name = "branch_id")
    private Long BranchID;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Departement Department;

    @Column(name = "payment_id", unique = true)
    private Long PaymentID;

    @Column(name = "package_id", unique = true)
    private Long PackageID;

    @Column(name = "event_id", unique = true)
    private Long EventID;

    @OneToMany(mappedBy = "employee_id", cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "employee_phone", unique = true)
    private Vector<EmployeePhone> EmployeePhoneNumbers = new Vector<>();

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

    public int[] getDateOfBirth() {
        return DateOfBirth;
    }

    public void setDateOfBirth(int day, int month, int year) {
        DateOfBirth[0] = day;
        DateOfBirth[1] = month;
        DateOfBirth[2] = year;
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

    public Long getVehicleID() {
        return VehicleID;
    }

    public Long getBranchID() {
        return BranchID;
    }

    public Departement getDepartement() {
        return this.Department;
    }

    public Long getPaymentID() {
        return PaymentID;
    }

    public Long getPackageID() {
        return PackageID;
    }

    public Long getEventID() {
        return EventID;
    }
}