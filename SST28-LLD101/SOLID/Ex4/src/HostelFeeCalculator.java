import java.util.*;

public class HostelFeeCalculator {

    private final FakeBookingRepo repo;

    public HostelFeeCalculator(FakeBookingRepo repo) {
        this.repo = repo;
    }

    public void process(BookingRequest req) {

        // Room pricing (no switch here anymore)
        RoomPricing roomPricing = RoomPricingFactory.create(req.roomType);
        Money monthly = roomPricing.monthly();

        // Add-on pricing (no branching here anymore)
        for (AddOn addOn : req.addOns) {
            AddOnPricing pricing = AddOnPricingFactory.create(addOn);
            monthly = monthly.plus(pricing.monthly());
        }

        Money deposit = new Money(5000.00);

        // Printing separated
        ReceiptPrinter.print(req, monthly, deposit);

        // Deterministic booking ID (must stay identical)
        String bookingId = "H-" + (7000 + new Random(1).nextInt(1000));

        repo.save(bookingId, req, monthly, deposit);
    }
}