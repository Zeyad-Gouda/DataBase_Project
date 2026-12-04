package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "vehicle", indexes = {
        @Index(name = "idx_vehicle_employee", columnList = "employee_id"),
        @Index(name = "idx_vehicle_branch", columnList = "branch_id")
})

public class Vehicle {

    @Id
    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "plate_number", nullable = false, unique = true, length = 100)
    private String plateNumber;

    @Column(name = "vehicle_type", nullable = false, length = 50)
    private String vehicleType;

    @Column(name = "vehicle_model", nullable = false, length = 50)
    private String vehicleModel;

    @Column(name = "vehicle_status", nullable = false, length = 500)
    private String vehicleStatus;

    @Column(name = "capacity_weight", precision = 10, scale = 2)
    private Double capacityWeight;

    @ManyToOne
    @JoinColumn(name = "branch_id", nullable = true, foreignKey = @ForeignKey(name = "fk_vehicle_branch"))
    private Branch branch;

    @OneToOne
    @JoinColumn(name = "employee_id", nullable = true, foreignKey = @ForeignKey(name = "fk_vehicle_employee"))
    private Employee driver;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Package> packages = new ArrayList<>();

    public List<Package> getPackages() {
        return this.packages;
    }

    public void addPackage(Package package1) {
        this.packages.add(package1);
        package1.setVehicle(this);
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public String getVehicleStatus() {
        return vehicleStatus;
    }

    public void setVehicleStatus(String vehicleStatus) {
        this.vehicleStatus = vehicleStatus;
    }

    public Double getCapacityWeight() {
        return capacityWeight;
    }

    public void setCapacityWeight(Double capacityWeight) {
        this.capacityWeight = capacityWeight;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Employee getEmployee() {
        return driver;
    }

    public void setEmployee(Employee employee) {
        this.driver = employee;
    }

    public static List<Vehicle> ReadVehicleFromCSV(String CSVPath) {

        List<Vehicle> vehicles = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                Vehicle vehicle = new Vehicle();

                String[] s = line.split(",");

                Long id = Long.parseLong(s[0]);
                vehicle.setVehicleId(id);

                String plate = s[1];
                vehicle.setPlateNumber(plate);

                String type = s[2];
                vehicle.setVehicleType(type);

                String model = s[3];
                vehicle.setVehicleModel(model);

                String status = s[4];
                vehicle.setVehicleStatus(status);

                Double capacity = Double.parseDouble(s[5]);
                vehicle.setCapacityWeight(capacity);

                vehicles.add(vehicle);

                line = br.readLine();
            }
            System.out.println("Vehicles were Loaded Succesfulyy!!");

        } catch (Exception ex) {
            System.out.println("All vehicles can't find someone to drive them ToT " + ex.getMessage());
        }

        return vehicles;
    }

    public static void AssignDrivers(String PahtCsv, List<Employee> employees, List<Vehicle> vehicles) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                if (7 < s.length && !s[7].isBlank()) {

                    int employeeid = Integer.parseInt(s[7]);
                    int vehicleid = Integer.parseInt(s[0]);

                    vehicles.get(vehicleid - 1).setEmployee(employees.get(employeeid - 1));
                    employees.get(employeeid - 1).setVehicle(vehicles.get(vehicleid - 1));
                }

                line = br.readLine();
            }
            System.out.println("Vehicles has drivers :D ");

        } catch (Exception e) {

            System.out.println("I'm in Cars => Assign Employye, come find me :D " + e.getMessage());
        }

    }

    public static void AssignBranch(String PahtCsv, List<Branch> branchs, List<Vehicle> vehicles) {

        try (BufferedReader br = Files.newBufferedReader(Path.of(PahtCsv))) {

            br.readLine();
            String line = br.readLine();

            while (line != null) {

                String[] s = line.split(",");

                if (!s[6].isBlank()) {

                    int branchid = Integer.parseInt(s[6]);
                    int vehicleid = Integer.parseInt(s[0]);

                    vehicles.get(vehicleid - 1).setBranch(branchs.get(branchid - 1));
                }

                line = br.readLine();
            }
            System.out.println("Vehicles belong to a branch :] ");

        } catch (Exception e) {

            System.out.println("I'm in Cars => Assign Branch due to Skill issues : " + e.getMessage());
        }

    }

}