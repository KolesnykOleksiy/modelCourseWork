package com.oleskii.course.service;

import com.oleskii.course.Entity.Analytics;
import com.oleskii.course.observer.Observer;
import com.oleskii.course.strategy.AnalyticsStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService implements Observer {

    private final ApplicationContext context;

    public String getReport(String strategyName) {
        AnalyticsStrategy strategy = (AnalyticsStrategy) context.getBean(strategyName);
        Analytics analytics = new Analytics();
        analytics.setStrategy(strategy);
        return analytics.run();
    }

    @Override
    public void update(String message) {
        System.out.println("AnalyticsService received an update: " + message);
    }
}
