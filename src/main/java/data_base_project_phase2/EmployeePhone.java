package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "employee_phone", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "employee_id", "employee_phone" })
})

public class EmployeePhone {

    @Column(name = "employee_id", nullable = false)
    private Long EmployeeID;

    @Column(name = "employee_phone", unique = true)
    private String employeePhone;

    public String getEmployeePhone() {
        return employeePhone;
    }

    public void setEmployeePhone(String employeePhone) {
        this.employeePhone = employeePhone;
    }

    public Long getEmployeeID() {
        return EmployeeID;
    }

    public void setEmployeeID(Long EmpID) {
        this.EmployeeID = EmpID;
    }

    public ArrayList<EmployeePhone> ReadEmployeesPhonesFromCSV(String CSVPath) {

        ArrayList<EmployeePhone> Phones = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath), StandardCharsets.UTF_8)) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] l = line.split(",");

                EmployeePhone ep = new EmployeePhone();
                ep.setEmployeeID(Long.parseLong(l[0]));
                ep.setEmployeePhone(l[1]);

            }

        } catch (Exception ex) {
            System.out.println("You didn't See that Coming huh! " + ex.getMessage());
        }

        return Phones;
    }

    public boolean InsertEmployeePhone(EntityManagerFactory emf, EmployeePhone ep) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            em.persist(ep);
            em.getTransaction().commit();

            System.out.println("Employee : " + ep.EmployeeID + " Has thier Phone Inserted");

            return true;
        } catch (Exception exception) {
            System.out.println("STOOPIDD " + exception.getMessage());

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            em.close();
        }
    }

    public void InsertAllEmployeesPhones(EntityManagerFactory emf, String PathCsv) {

        int fail = 0;

        ArrayList<EmployeePhone> employeesPhones = ReadEmployeesPhonesFromCSV(PathCsv);

        for (EmployeePhone ep : employeesPhones)
            if (!InsertEmployeePhone(emf, ep))
                fail++;

        System.out.println(fail + " Insertions Failed Succesfully ");
    }
}