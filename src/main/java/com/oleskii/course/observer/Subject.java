package com.oleskii.course.observer;

import jakarta.persistence.Transient;
import java.util.ArrayList;
import java.util.List;

public abstract class Subject {

    @Transient
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer observer) {
        observers.add(observer);
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}
