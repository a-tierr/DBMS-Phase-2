package carwash.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "Review")
@Check(constraints = "\"Rating\" BETWEEN 1 AND 5")
public class Review {

    @EmbeddedId
    private ReviewId id;

    @Column(name = "Rating", nullable = false)
    private BigDecimal rating;

    @Column(name = "Comment")
    private String comment;

    @Column(name = "Review_Date", nullable = false)
    private LocalDate reviewDate;

    @ManyToOne
    @JoinColumns({
            @JoinColumn(
                    name = "Appointment_ID",
                    referencedColumnName = "Appointment_ID",
                    insertable = false,
                    updatable = false
            ),
            @JoinColumn(
                    name = "Customer_ID",
                    referencedColumnName = "Customer_ID",
                    insertable = false,
                    updatable = false
            )
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Appointment appointment;

    @ManyToOne
    @JoinColumn(name = "Customer_ID", nullable = false)
    private Customer customer;

    public Review(){
    }

    public ReviewId getId() {
        return id;
    }

    public void setId(ReviewId id) {
        this.id = id;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDate getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(LocalDate reviewDate) {
        this.reviewDate = reviewDate;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
