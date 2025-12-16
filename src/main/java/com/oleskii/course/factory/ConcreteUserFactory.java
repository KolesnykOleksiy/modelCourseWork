package com.oleskii.course.factory;

import com.oleskii.course.Entity.*;
import org.springframework.stereotype.Component;

@Component
public class ConcreteUserFactory implements UserFactory {

    @Override
    public User createUser(String role) {
        if ("CLIENT".equalsIgnoreCase(role)) {
            return new Client();
        } else if ("MASTER".equalsIgnoreCase(role)) {
            return new Master();
        } else if ("OWNER".equalsIgnoreCase(role)) {
            return new Owner();
        } else if ("ADMIN".equalsIgnoreCase(role)) {
            return new Admin();
        }
        throw new IllegalArgumentException("Unknown role: " + role);
    }
}
