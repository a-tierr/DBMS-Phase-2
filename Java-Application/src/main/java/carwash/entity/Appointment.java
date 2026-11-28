package carwash.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(
        name = "Appointment",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"Appointment_ID", "Customer_ID"})
        }
)
@Check(constraints = "\"Status\" IN ('Pending', 'In Progress', 'Completed', 'Cancelled')")
public class Appointment {

    @Id
    @Column(name = "Appointment_ID")
    private int appointmentId;

    @Column(name = "Date", nullable = false)
    private LocalDate date;

    @Column(name = "Time", nullable = false)
    private LocalTime time;

    @ColumnDefault("'Pending'")
    @Column(name = "Status", nullable = false)
    private String status = "Pending";

    @Column(name = "Car_ID", nullable = false)
    private int carId;

    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }

    @ManyToOne
    @JoinColumn(name = "Customer_ID", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(name = "Car_ID", referencedColumnName = "Car_ID", nullable = false),
            @JoinColumn(name = "Customer_ID", referencedColumnName = "Customer_ID", insertable = false, updatable = false, nullable = false)
    })
    private Car car;

    @ManyToOne
    @JoinColumn(name = "Employee_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    private Employee employee;


    @OneToMany(mappedBy = "appointment")
    private List<AppointmentService> appointmentServices = new ArrayList<>();

    @OneToMany(mappedBy = "appointment")
    private List<Review> reviews = new ArrayList<>();

    @OneToOne(mappedBy = "appointment")
    private Payment payment;

    public Appointment(){
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public List<AppointmentService> getAppointmentServices() {
        return appointmentServices;
    }

    public void setAppointmentServices(List<AppointmentService> appointmentServices) {
        this.appointmentServices = appointmentServices;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }
}
