package carwash.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(
        name = "Car",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"Car_ID", "Customer_ID"}
                )
        }
)
@Check(constraints = "\"Size\" IN ('Small', 'Medium', 'Large')")
public class Car {
    @Id
    @Column(name = "Car_ID")
    private int carId;

    @Column(name = "Plate_Number", nullable = false, unique = true)
    private String plateNumber;

    @Column(name = "Model", nullable = false)
    private String model;

    @Column(name = "Color")
    private String color;

    @Column(name = "Size")
    private String size;

    @ManyToOne
    @JoinColumn(name = "Customer_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Customer customer;

    @OneToMany(mappedBy = "car")
    private List<Appointment> appointments = new ArrayList<>();

    public Car(){
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }
}
