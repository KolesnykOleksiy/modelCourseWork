package com.oleskii.course.Entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("OWNER")
public class Owner extends User {

    public void viewAnalytics() {

    }

    public void configureBusinessProcesses() {

    }

    public void monitorStaff() {

    }
}
