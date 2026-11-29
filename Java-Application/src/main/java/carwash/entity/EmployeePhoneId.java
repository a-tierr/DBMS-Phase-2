package carwash.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class EmployeePhoneId implements Serializable{
    @Column(name = "Employee_ID")
    private int employeeId;

    @Column(name = "Phone")
    private String phone;

    public EmployeePhoneId(){
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EmployeePhoneId that = (EmployeePhoneId) o;
        return employeeId == that.employeeId && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, phone);
    }
}
