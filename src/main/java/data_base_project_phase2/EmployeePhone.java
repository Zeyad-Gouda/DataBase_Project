package data_base_project_phase2;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_phone", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "employee_id", "employee_phone" })
})

public class EmployeePhone {

    @Column(name = "employee_id", nullable = false)
    private Employee employee;

    @Column(name = "employee_phone", unique = true)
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

}
