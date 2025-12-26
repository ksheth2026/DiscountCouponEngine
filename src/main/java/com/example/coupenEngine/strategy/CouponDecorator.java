package com.example.coupenEngine.strategy;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public abstract class CouponDecorator implements DiscountCoupon {
    protected DiscountCoupon discountCoupon;
    public CouponDecorator(DiscountCoupon discountCoupon) {
        this.discountCoupon = discountCoupon;
    }
}
