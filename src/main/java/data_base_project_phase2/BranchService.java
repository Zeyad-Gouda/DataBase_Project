package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "offered_at", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "service_id", "branch_id" })
})

public class BranchService {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_id")
    private Service service;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id")
    private Branch branch;

    public Long getId() {
        return Id;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public static List<BranchService> ReadBrancServicesFromCSV(String CSVPath,
            List<Branch> branchs, List<Service> services) {

        List<BranchService> branchServices = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] l = line.split(",");

                int serviceid = Integer.parseInt(l[0]);
                int branchid = Integer.parseInt(l[1]);

                Branch branch = branchs.get(branchid - 1);
                Service service = services.get(serviceid - 1);

                BranchService branchService = new BranchService();
                branchService.setBranch(branch);
                branchService.setService(service);

                branchServices.add(branchService);

                branch.addService(branchService);
                service.addBranche(branchService);

                line = br.readLine();

            }
            System.out.println("Branch offer a lot of services now !!");

        } catch (Exception ex) {
            System.out.println("Your branchs don't offer any services : " + ex.getMessage());
        }
        return branchServices;
    }

}
