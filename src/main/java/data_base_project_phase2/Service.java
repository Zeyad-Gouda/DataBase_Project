package data_base_project_phase2;

import jakarta.persistence.*;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;

@Entity
@Table(name = "service")
public class Service {

    @Id
    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "service_name", nullable = false, length = 100)
    private String serviceName;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "delivery_speed", length = 50)
    private String deliverySpeed;

    @Column(length = 500)
    private String description;

    @Column(name = "insurance_included", nullable = false)
    private boolean insuranceIncluded;

    @OneToMany(mappedBy = "service")
    private List<Package> packages = new ArrayList<>();

    @OneToMany(mappedBy = "service")
    private List<BranchService> branches = new ArrayList<>();

    // TODO : Make Sure the right Package is created after Crating the Package file
    // This Package is taken from java libraries , not OUR Package ==> YET

    public Service(Long id, String serviceName, String category, String deliverySpeed,
            String description, boolean insuranceIncluded) {
        this.serviceId = id;
        this.serviceName = serviceName;
        this.category = category;
        this.deliverySpeed = deliverySpeed;
        this.description = description;
        this.insuranceIncluded = insuranceIncluded;
    }

    // For a new package
    // public void addPackage(Package pkg) {
    // packages.add(pkg); // the service knows the package
    // pkg.setService(this); // the package knows the service
    // }

    public List<BranchService> getBranches() {
        return branches;
    }

    public void addBranche(BranchService branch) {
        this.branches.add(branch);
    }

    public List<Package> getPackages() {
        return packages;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDeliverySpeed() {
        return deliverySpeed;
    }

    public void setDeliverySpeed(String deliverySpeed) {
        this.deliverySpeed = deliverySpeed;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isInsuranceIncluded() {
        return insuranceIncluded;
    }

    public void setInsuranceIncluded(boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }

    public static List<Service> ReadServiceFromCSV(String CSVPath) {

        List<Service> services = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] l = line.split(",");

                Long id = Long.parseLong(l[0]);
                String name = l[1];
                String category = l[2];
                String deleverySpeed = l[3];
                String description = l[4];
                Boolean isInsuranceIncluded = Boolean.parseBoolean(l[5]);

                Service s = new Service(id, name, category, deleverySpeed, description, isInsuranceIncluded);
                services.add(s);

                line = br.readLine();

            }
            System.out.println("Services Loaded Succesfulyy!!");

        } catch (Exception ex) {
            System.out.println("You didn't See that Coming huh! " + ex.getMessage());
        }

        return services;
    }

}