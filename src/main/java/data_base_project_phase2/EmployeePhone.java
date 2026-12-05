package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "employee_phone", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "employee_id", "employee_phone" })
})

public class EmployeePhone {

    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long phoneID;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "employee_phone")
    private String employeePhone;

    public String getEmployeePhone() {
        return employeePhone;
    }

    public void setEmployeePhone(String employeePhone) {
        this.employeePhone = employeePhone;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee e) {
        this.employee = e;
    }

    public Long getPhoneId() {
        return this.phoneID;
    }

    public static List<EmployeePhone> ReadEmployeesPhonesFromCSV(String CSVPath, List<Employee> employees) {

        List<EmployeePhone> Phones = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of(CSVPath))) {

            br.readLine();

            String line = br.readLine();

            while (line != null) {

                String[] l = line.split(",");

                int id = Integer.parseInt(l[0]);
                Employee e = employees.get(id - 1);

                EmployeePhone ep = new EmployeePhone();
                e.addPhone(ep);
                ep.setEmployeePhone(l[1]);
                Phones.add(ep);

                line = br.readLine();

            }
            System.out.println("Employees Phones were Loaded Succesfulyy!!");

        } catch (Exception ex) {
            System.out.println("I Can't READ your phone Number ToT : " + ex.getMessage());
        }
        return Phones;
    }

    public void DeleteEmployeePhone(EntityManagerFactory emf, Long id) {

        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();
            EmployeePhone e = em.find(EmployeePhone.class, id);

            System.out.println("Deleting Employee " + e.getEmployee().getName() + "Phone");
            em.remove(e);
            em.getTransaction().commit();
            System.out.print(e.getEmployee().getName() + "Phone ");
            System.out.println(e.getEmployeePhone() + " Was Deleted Succesfulyy!!");

        } catch (Exception e) {

            System.out.println(e.getMessage());

            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

        } finally {
            em.close();
        }
    }

}