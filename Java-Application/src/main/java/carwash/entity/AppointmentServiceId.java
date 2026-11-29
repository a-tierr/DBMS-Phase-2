package carwash.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class AppointmentServiceId implements Serializable{

    @Column(name = "Appointment_ID")
    private int appointmentId;

    @Column(name = "Service_ID")
    private int serviceId;

    public AppointmentServiceId(){
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AppointmentServiceId that = (AppointmentServiceId) o;
        return appointmentId == that.appointmentId && serviceId == that.serviceId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(appointmentId, serviceId);
    }
}
