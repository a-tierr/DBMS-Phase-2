package carwash.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "Customer")
@Check(constraints = "\"Visit_Points\" >= 0")
public class Customer {
    @Id
    @Column(name = "Customer_ID")
    private int customerId;

    @Column(name = "Fname", nullable = false)
    private String fname;

    @Column(name = "Lname", nullable = false)
    private String lname;

    @Column(name = "Visit_Points", nullable = false)
    @ColumnDefault("0")
    private int visitPoints = 0;

    @OneToMany(mappedBy = "customer")
    private List<CustomerPhone> phones = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Car> cars = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Appointment> appointments = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Review> reviews = new ArrayList<>();

    public Customer(){
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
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

    public int getVisitPoints() {
        return visitPoints;
    }

    public List<CustomerPhone> getPhones() {
        return phones;
    }

    public void setPhones(List<CustomerPhone> phones) {
        this.phones = phones;
    }

    public void setVisitPoints(int visitPoints) {
        this.visitPoints = visitPoints;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void setCars(List<Car> cars) {
        this.cars = cars;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
