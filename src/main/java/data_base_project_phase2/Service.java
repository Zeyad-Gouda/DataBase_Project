package com.mycompany.mavenproject1;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "service")
public class Service {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private List<Package> packages = new ArrayList<>(); // 1:N relation

    public Service() { }

    public Service(String serviceName, String category, String deliverySpeed,
                   String description, boolean insuranceIncluded) {
        this.serviceName = serviceName;
        this.category = category;
        this.deliverySpeed = deliverySpeed;
        this.description = description;
        this.insuranceIncluded = insuranceIncluded;
    }
    
    // For a new package
    public void addPackage(Package pkg) {
        packages.add(pkg);       // the service knows the package
        pkg.setService(this);    // the package knows the service
    }
    
    public List<Package> getPackages() {
        return packages;
    }

    public Long getServiceId() { return serviceId; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDeliverySpeed() { return deliverySpeed; }
    public void setDeliverySpeed(String deliverySpeed) { this.deliverySpeed = deliverySpeed; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isInsuranceIncluded() { return insuranceIncluded; }
    public void setInsuranceIncluded(boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }
}