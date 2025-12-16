package com.oleskii.course.Entity;

import com.oleskii.course.strategy.AnalyticsStrategy;
import lombok.Data;
import java.time.LocalDate;

@Data
public class Analytics {

    private LocalDate collectionDate;
    private AnalyticsStrategy strategy;

    public void setStrategy(AnalyticsStrategy strategy) {
        this.strategy = strategy;
    }

    public String run() {
        if (strategy == null) {
            throw new IllegalStateException("Strategy not set");
        }
        strategy.calculate(null); 
        return strategy.generateReport();
    }
}
