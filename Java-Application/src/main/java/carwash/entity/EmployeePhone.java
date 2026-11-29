package carwash.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "Employee_Phone")
public class EmployeePhone {

    @EmbeddedId
    private EmployeePhoneId id;

    @ManyToOne
    @MapsId("employeeId")
    @JoinColumn(name = "Employee_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Employee employee;

    public EmployeePhone(){
    }

    public EmployeePhoneId getId() {
        return id;
    }

    public void setId(EmployeePhoneId id) {
        this.id = id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
