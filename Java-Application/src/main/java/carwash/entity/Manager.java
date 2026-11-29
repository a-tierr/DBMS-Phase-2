package carwash.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.Check;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "Manager")
@Check(constraints = "\"Hire_Date\" > \"Birth_Date\"")
public class Manager {
    @Id
    @Column(name = "Manager_ID")
    private int managerId;

    @Column(name = "Fname", nullable = false)
    private String fname;

    @Column(name = "Lname", nullable = false)
    private String lname;

    @Column(name = "SSN", unique = true, nullable = false)
    private String ssn;

    @Column(name = "Hire_Date", nullable = false)
    private LocalDate hireDate;

    @Column(name = "Birth_Date", nullable = false)
    private LocalDate birthDate;

    @OneToMany(mappedBy = "manager")
    private List<Employee> employees = new ArrayList<>();

    public Manager(){
    }

    public int getManagerId(){
        return managerId;
    }

    public void setManagerId(int managerId){
        this.managerId = managerId;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
