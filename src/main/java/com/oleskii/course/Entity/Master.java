package com.oleskii.course.Entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("MASTER")
public class Master extends User {

    private String specialization;
    private Float rating;

    public void viewSchedule() {

    }

    public void setDayOff() {

    }
}
