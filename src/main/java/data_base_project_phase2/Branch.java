package data_base_project_phase2;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import java.nio.file.Path;
import java.nio.file.Files;

@Entity
@Table(name = "branch", indexes = { @Index(name = "idx_branch_employee", columnList = "manager_id") })

public class Branch {

    @Id
    @Column(name = "branch_id", nullable = false)
    private Long BranchID;

    @Column(name = "branch_name")
    private String BranchName;

    @Column(name = "opening_hours")
    private String OpeningHours;

    @Column(name = "branch_street")
    private String BranchStreet;

    @Column(name = "branch_city")
    private String BranchCity;

    @Column(name = "postal_code")
    private Long PostalCode;

    @Column(name = "branch_email")
    private String BranchEmail;

    @OneToOne
    @JoinColumn(name = "manager_id", unique = true)
    private Employee Manager;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BranchPhone> BranchPhoneNumbers = new ArrayList<>();

    @OneToMany(mappedBy = "branch")
    private List<BranchService> services = new ArrayList<>();

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Package> packages = new ArrayList<>();

    public List<Package> getPackages() {
        return this.packages;
    }

    public void addPackage(Package package1) {
        this.packages.add(package1);
        package1.setBranch(this);
    }

    public Long getBranchID() {
        return BranchID;
    }

    public void setBranchID(Long branchID) {
        BranchID = branchID;
    }

    public String getBranchName() {
        return BranchName;
    }

    public void setBranchName(String branchName) {
        BranchName = branchName;
    }

    public String getOpeningHours() {
        return OpeningHours;
    }

    public void setOpeningHours(String openingHours) {
        OpeningHours = openingHours;
    }

    public String getBranchStreet() {
        return BranchStreet;
    }

    public void setBranchStreet(String branchStreet) {
        BranchStreet = branchStreet;
    }

    public String getBranchCity() {
        return BranchCity;
    }

    public void setBranchCity(String branchCity) {
        BranchCity = branchCity;
    }

    public Long getPostalCode() {
        return PostalCode;
    }

    public void setPostalCode(Long postalCode) {
        PostalCode = postalCode;
    }

    public String getBranchEmail() {
        return BranchEmail;
    }

    public void setBranchEmail(String branchEmail) {
        BranchEmail = branchEmail;
    }

    public Employee getManager() {
        return Manager;
    }

    public void setManager(Employee manager) {
        Manager = manager;
    }

    public List<BranchPhone> getBranchPhoneNumbers() {
        return BranchPhoneNumbers;
    }

    public void addPhone(BranchPhone phone) {
        BranchPhoneNumbers.add(phone);
        phone.setBranch(this);
    }

    public List<BranchService> getServices() {
        return services;
    }

    public void addService(BranchService service) {
        this.services.add(service);
    }

    public static List<Branch> ReadBranchFromFile(String PathCSV) {

        List<Branch> branchs = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCSV))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] arr = line.split(",");

                Branch b = new Branch();

                Long id = Long.parseLong(arr[0]);
                b.setBranchID(id);

                String name = arr[1];
                b.setBranchName(name);

                String openingHours = arr[2];
                b.setOpeningHours(openingHours);

                String branchStreet = arr[3];
                b.setBranchStreet(branchStreet);

                String branchCity = arr[4];
                b.setBranchCity(branchCity);

                Long postalCode = Long.parseLong(arr[5]);
                b.setPostalCode(postalCode);

                String branchEmail = arr[6];
                b.setBranchEmail(branchEmail);

                branchs.add(b);

                line = br.readLine();

            }

            System.out.println("Branch is loaded <3 ");
        } catch (Exception e) {
            System.out.println("I'm in Branch.ReadFromFile : " + e.getMessage());
        }

        return branchs;
    }

    public static void AssignManagers(String PathCsv, List<Branch> branchs,
            List<Employee> employees) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PathCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String arr[] = line.split(",");

                if (!arr[7].isBlank()) {

                    int branchId = Integer.parseInt(arr[0]);
                    int managerId = Integer.parseInt(arr[7]);

                    branchs.get(branchId - 1).setManager(employees.get(managerId - 1));
                }
                line = br.readLine();
            }

            System.out.println("Manager is Assigned to Branch ");

        } catch (Exception e) {
            System.out.println("Come fimd me in branch.AssignManager ToT : " + e.getMessage());
        }
    }
}