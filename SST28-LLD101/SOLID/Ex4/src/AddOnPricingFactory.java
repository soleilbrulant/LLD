public class AddOnPricingFactory {

    public static AddOnPricing create(AddOn a) {
        return switch (a) {
            case MESS -> new MessAddOn();
            case LAUNDRY -> new LaundryAddOn();
            case GYM -> new GymAddOn();
        };
    }
}