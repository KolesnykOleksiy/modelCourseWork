package com.oleskii.course.service;

import com.oleskii.course.Entity.User;
import com.oleskii.course.dto.UserDto;
import com.oleskii.course.factory.UserFactory;
import com.oleskii.course.observer.Subject;
import com.oleskii.course.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService extends Subject {

    private final UserRepository userRepository;
    private final UserFactory userFactory;

    public UserService(UserRepository userRepository, UserFactory userFactory, AnalyticsService analyticsService) {
        this.userRepository = userRepository;
        this.userFactory = userFactory;
        this.attach(analyticsService);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(String role, UserDto userDto) {
        User user = userFactory.createUser(role);
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        User savedUser = userRepository.save(user);

        notifyObservers("New user created with role: " + role + " and ID: " + savedUser.getId());

        return savedUser;
    }

    public User updateUser(Integer id, UserDto userDto) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setName(userDto.getName());
            user.setEmail(userDto.getEmail());
            user.setPhone(userDto.getPhone());
            return userRepository.save(user);
        }
        return null;
    }

    public void deleteUser(Integer id) {
        userRepository.deleteById(id);
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }
}
