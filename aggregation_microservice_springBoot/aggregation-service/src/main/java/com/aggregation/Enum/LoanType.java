package com.aggregation.Enum;

public enum LoanType {
    HOME(6.75, 36),
    PERSONAL(10.5, 36),
    EDUCATION(5.5, 36),
    CAR(7.05, 36),
    BUSINESS(7.25, 36),
    GOLD(8.95, 36),
    CREDIT_CARD(17, 36);

    private final double interestRate;
    private final int maxTenure;

    LoanType(double interestRate, int maxTenure) {
        this.interestRate = interestRate;
        this.maxTenure = maxTenure;
    }

    public double getInterestRate() {
        return interestRate;
    }
    public int getMaxTenure() {
        return maxTenure;
    }
}
