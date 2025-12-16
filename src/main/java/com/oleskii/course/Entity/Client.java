package com.oleskii.course.Entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("CLIENT")
public class Client extends User {

    private Date registrationDate;

    public void book_service() {
        // Booking logic
    }

    public void cancel_appointment() {
        // Cancellation logic
    }



    public void leave_review() {
        // Review logic
    }
}
