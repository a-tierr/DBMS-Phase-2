package carwash.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "Appointment_Service")
@Check(constraints = "\"Quantity\" > 0")
public class AppointmentService {

    @EmbeddedId
    private AppointmentServiceId id;

    @ColumnDefault("1")
    @Column(name = "Quantity", nullable = false)
    private int quantity = 1;

    @ManyToOne
    @MapsId("appointmentId")
    @JoinColumn(name = "Appointment_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Appointment appointment;

    @ManyToOne
    @MapsId("serviceId")
    @JoinColumn(name = "Service_ID", nullable = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    private Service service;

    public AppointmentService(){
    }

    public AppointmentServiceId getId() {
        return id;
    }

    public void setId(AppointmentServiceId id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }
}
