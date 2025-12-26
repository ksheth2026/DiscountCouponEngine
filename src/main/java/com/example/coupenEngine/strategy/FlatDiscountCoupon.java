package com.example.coupenEngine.strategy;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public class FlatDiscountCoupon extends CouponDecorator {
    private Double flatDiscount;

    public FlatDiscountCoupon(CouponDecorator couponDecorator) {
        super(couponDecorator);
    }
    public Double getFlatDiscount() {
        return flatDiscount;
    }

    public void setFlatDiscount(Double flatDiscount) {
        this.flatDiscount = flatDiscount;
    }
    @Override
    public double totalDiscount(Double amt) {
        double discountedAmount = Math.max(0, amt - flatDiscount);
        return flatDiscount + (discountCoupon != null? discountCoupon.totalDiscount(discountedAmount): 0);
    }
}
