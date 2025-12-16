package com.oleskii.course.Entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    public void createService() {

    }

    public void manageSchedule() {

    }

    public void moderateReviews() {

    }

    public void manageContent() {

    }
}
