package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "branch_phone", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "branch_id", "branch_phone" })
})

public class BranchPhone {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long phoneID;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @Column(name = "branch_phone")
    private String phoneNumber;

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public Branch getBranch() {
        return this.branch;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public static List<BranchPhone> ReadBranchsPhonesFromCSV(String CSVPath, List<Branch> branchs) {

        List<BranchPhone> Phones = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] l = line.split(",");

                int id = Integer.parseInt(l[0]);
                Branch b = branchs.get(id - 1);

                BranchPhone bp = new BranchPhone();
                b.addPhone(bp);
                bp.setPhoneNumber(l[1]);
                Phones.add(bp);

                line = br.readLine();

            }

            System.out.println("PHONE No. of branchs were Imported");
        } catch (Exception ex) {
            System.out.println("I Can't READ Branchs phone Number ToT : " + ex.getMessage());
        }

        return Phones;
    }

}