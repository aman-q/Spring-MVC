package com.example.EMS;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name ="Department")
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String dept_name;

    @OneToMany(mappedBy = "department")
    private List<Employee> employeeList;

    public long getId() {
        return id;
    }
    @NotBlank()
    public String getDept_name() {
        return dept_name;
    }

    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    public void setEmployeeList(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDept_name(String dept_name) {
        this.dept_name = dept_name;
    }
}
