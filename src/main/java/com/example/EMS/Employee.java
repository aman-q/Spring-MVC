package com.example.EMS;

import jakarta.persistence.*;

import javax.naming.Name;

@Entity
@Table(name = "Employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String f_name;
    private String s_name;
    private String email;
    private String image_url;
    private Double salary;

    public void setId(long id) {
        this.id = id;
    }

    public void setF_name(String f_name) {
        this.f_name = f_name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setS_name(String s_name) {
        this.s_name = s_name;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public long getId() {
        return id;
    }

    public String getF_name() {
        return f_name;
    }

    public String getS_name() {
        return s_name;
    }

    public String getEmail() {
        return email;
    }

    public String getImage_url() {
        return image_url;
    }

    public Double getSalary() {
        return salary;
    }

    public Department getDepartment() {
        return department;
    }



    @ManyToOne
    @JoinColumn(name ="department_id")
    private Department department;

}
