package carwash.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReviewId implements Serializable{

    @Column(name = "Appointment_ID")
    private int appointmentId;

    @Column(name = "Review_ID")
    private int reviewId;

    public ReviewId(){
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ReviewId reviewId1 = (ReviewId) o;
        return appointmentId == reviewId1.appointmentId && reviewId == reviewId1.reviewId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(appointmentId, reviewId);
    }
}
