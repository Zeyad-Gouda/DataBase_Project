package data_base_project_phase2;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import jakarta.persistence.*;

@Entity
@Table(name = "departements")

public class Departement {

    // ================ Generated Here ===================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long DepartmentID;

    @Column(name = "department_name")
    private String DepartmentName;

    // ============= Passed from another Class ==========

    @JoinColumn(name = "manager_id")
    private Employee Manager;

    @Column(name = "branch_id")
    private Long BranchID;

    @OneToMany(mappedBy = "Department", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Employee> Employees = new ArrayList<>();

    public Employee getManager() {
        return Manager;
    }

    public Long getBranchID() {
        return BranchID;
    }

    public Long getDepartmentID() {
        return DepartmentID;
    }

    public void setDepartmentID(Long departmentID) {
        DepartmentID = departmentID;
    }

    public String getDepartmentName() {
        return DepartmentName;
    }

    public void setDepartmentName(String departmentName) {
        DepartmentName = departmentName;
    }

}
