package com.oleskii.course.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("serviceAnalytics")
public class ServiceAnalytics implements AnalyticsStrategy {

    @Override
    public BigDecimal calculate(Object data) {
        return BigDecimal.ZERO;
    }

    @Override
    public String generateReport() {
        return "Service report";
    }
}
