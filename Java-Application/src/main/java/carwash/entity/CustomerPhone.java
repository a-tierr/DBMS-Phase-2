package carwash.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "Customer_Phone")
public class CustomerPhone {

    @EmbeddedId
    private CustomerPhoneId id;

    @ManyToOne
    @MapsId("customerId")
    @JoinColumn(name = "Customer_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Customer customer;

    public CustomerPhone(){
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public CustomerPhoneId getId() {
        return id;
    }

    public void setId(CustomerPhoneId id) {
        this.id = id;
    }
}
