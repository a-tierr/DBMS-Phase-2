package carwash.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.ColumnDefault;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "Payment")
@Check(constraints = "\"Amount\" > 0")
@Check(constraints = "\"Payment_Method\" IN ('Cash', 'Card', 'Wallet')")
@Check(constraints = "\"Status\" IN ('Paid', 'Refunded')")
public class Payment {

    @Id
    @Column(name = "Payment_ID")
    private int paymentId;

    @Column(name = "Amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "Payment_Date", nullable = false)
    private LocalDate paymentDate;

    @Column(name = "Payment_Method", nullable = false)
    private String paymentMethod;

    @ColumnDefault("'Paid'")
    @Column(name = "Status", nullable = false)
    private String status = "Paid";

    @OneToOne
    @JoinColumn(name = "Appointment_ID", nullable = false, unique = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Appointment appointment;

    public Payment(){
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }
}
