import java.util.*;

public class PricingService {

    private final TaxPolicy taxPolicy;
    private final DiscountPolicy discountPolicy;

    public PricingService(TaxPolicy taxPolicy, DiscountPolicy discountPolicy) {
        this.taxPolicy = taxPolicy;
        this.discountPolicy = discountPolicy;
    }

    public PricingResult calculate(String customerType,
                                    double subtotal,
                                    int distinctLines) {

        double taxPct = taxPolicy.taxPercent(customerType);
        double tax = subtotal * (taxPct / 100.0);

        double discount =
                discountPolicy.discountAmount(customerType, subtotal, distinctLines);

        double total = subtotal + tax - discount;

        return new PricingResult(subtotal, taxPct, tax, discount, total);
    }
}