package carwash.entity;

import java.math.BigDecimal;
import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "Service")
@Check(constraints = "\"Price\" > 0")

public class Service {
    @Id
    @Column(name = "Service_ID")
    private int serviceId;

    @Column(name = "Service_Name", unique = true, nullable = false)
    private String serviceName;

    @Column(name = "Description")
    private String description;

    @Column(name = "Price", nullable = false)
    private BigDecimal price;

    @OneToMany(mappedBy = "service")
    private List<AppointmentService> appointmentServices = new ArrayList<>();

    public Service(){
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<AppointmentService> getAppointmentServices() {
        return appointmentServices;
    }

    public void setAppointmentServices(List<AppointmentService> appointmentServices) {
        this.appointmentServices = appointmentServices;
    }
}
