package data_base_project_phase2;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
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

    @ManyToOne(optional = false)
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

            System.out.println("Employee : " + ep.getEmployee().getEmployeeID() + " Has thier Phone Inserted");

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

    public void InsertAllEmployeesPhones(EntityManagerFactory emf, String PathCsv, List<Employee> employees) {

        int fail = 0;

        List<EmployeePhone> employeesPhones = ReadEmployeesPhonesFromCSV(PathCsv, employees);

        for (EmployeePhone ep : employeesPhones)
            if (!InsertEmployeePhone(emf, ep))
                fail++;

        System.out.println(fail + " Insertions Failed Succesfully ");
    }

    public void DeleteEmployeePhone(SessionFactory sessionFactory, Long id) {

        Session session = sessionFactory.openSession();

        try {

            Transaction transaction = session.beginTransaction();
            EmployeePhone e = session.get(EmployeePhone.class, id);

            System.out.println("Deleting Employee " + e.getEmployee().getName() + "Phone");
            session.remove(e);
            transaction.commit();

        } catch (Exception e) {

            System.out.println(e.getMessage());

            if (session.getTransaction().isActive())
                session.getTransaction().rollback();

        } finally {
            session.close();
        }
    }

}