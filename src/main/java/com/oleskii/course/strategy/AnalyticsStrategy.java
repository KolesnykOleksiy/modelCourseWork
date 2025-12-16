package com.oleskii.course.strategy;

import java.math.BigDecimal;

public interface AnalyticsStrategy {
    BigDecimal calculate(Object data);
    String generateReport();
}
