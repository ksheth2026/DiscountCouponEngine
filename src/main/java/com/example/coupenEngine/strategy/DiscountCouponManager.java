package com.example.coupenEngine.strategy;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public class DiscountCouponManager {
    public DiscountCoupon getDiscountCouponStrategy(CouponDecorator couponDecorator, DiscountStrategyType discountStrategyType) {
        switch (discountStrategyType) {
            case FLAT:
                return new FlatDiscountCoupon(couponDecorator);
            case PERCENTAGE:
                return new PercentageDiscount(couponDecorator);
        }

        return null;
    }
}
