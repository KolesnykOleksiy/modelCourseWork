package com.oleskii.course.factory;

import com.oleskii.course.Entity.User;

public interface UserFactory {
    User createUser(String role);
}
