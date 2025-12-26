package com.example.coupenEngine.strategy;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public class PercentageDiscount extends CouponDecorator {
    private double percentage;

    public PercentageDiscount(CouponDecorator couponDecorator) {
        super(couponDecorator);
    }

    @Override
    public double totalDiscount(Double amt) {
        return (amt * percentage) / 100 + (discountCoupon != null ? discountCoupon.totalDiscount(amt) : 0);
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }
}
