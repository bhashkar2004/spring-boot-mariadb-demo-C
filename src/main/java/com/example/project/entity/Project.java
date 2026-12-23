package com.example.project.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "status", nullable = false)
    private String status;
    @Column(name = "employee_id")
    private Long employeeId;
    @Column(name = "department_id")
    private Long departmentId;

    public Project() {}

    public Project(String name, String description, String status, Long employeeId, Long departmentId) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.employeeId = employeeId;
        this.departmentId = departmentId;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
}
