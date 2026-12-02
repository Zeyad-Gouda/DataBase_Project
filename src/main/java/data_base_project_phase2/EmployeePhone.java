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
            System.out.println("I Can't READ your phone Number ToT : " + ex.getMessage());
        }
        System.out.println("Employees Phones were Loaded Succesfulyy!!");
        return Phones;
    }

    public void DeleteEmployeePhone(SessionFactory sessionFactory, Long id) {

        Session session = sessionFactory.openSession();

        try {

            Transaction transaction = session.beginTransaction();
            EmployeePhone e = session.get(EmployeePhone.class, id);

            System.out.println("Deleting Employee " + e.getEmployee().getName() + "Phone");
            session.remove(e);
            transaction.commit();
            System.out.print(e.getEmployee().getName() + "Phone ");
            System.out.println(e.getEmployeePhone() + " Was Deleted Succesfulyy!!");

        } catch (Exception e) {

            System.out.println(e.getMessage());

            if (session.getTransaction().isActive())
                session.getTransaction().rollback();

        } finally {
            session.close();
        }
    }

}