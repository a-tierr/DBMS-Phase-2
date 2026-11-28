package carwash.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CustomerPhoneId implements Serializable{

    @Column(name = "Customer_ID")
    private int customerId;

    @Column(name = "Phone")
    private String phone;

    public CustomerPhoneId(){
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CustomerPhoneId that = (CustomerPhoneId) o;
        return customerId == that.customerId && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId, phone);
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
