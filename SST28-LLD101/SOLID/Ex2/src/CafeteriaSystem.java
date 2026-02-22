import java.util.*;

public class CafeteriaSystem {

    private final Map<String, MenuItem> menu = new LinkedHashMap<>();
    private final InvoiceStore store = new FileStore();
    private final PricingService pricingService =
            new PricingService(
                    new DefaultTaxPolicy(),
                    new DefaultDiscountPolicy()
            );
    private final InvoiceBuilder invoiceBuilder = new InvoiceBuilder();

    private int invoiceSeq = 1000;

    public void addToMenu(MenuItem i) {
        menu.put(i.id, i);
    }

    public void checkout(String customerType, List<OrderLine> lines) {

        String invId = "INV-" + (++invoiceSeq);

        double subtotal = 0.0;
        List<String> lineDetails = new ArrayList<>();

        for (OrderLine l : lines) {
            MenuItem item = menu.get(l.itemId);
            double lineTotal = item.price * l.qty;
            subtotal += lineTotal;

            lineDetails.add(
                    String.format("- %s x%d = %.2f\n",
                            item.name, l.qty, lineTotal)
            );
        }

        PricingResult result =
                pricingService.calculate(
                        customerType,
                        subtotal,
                        lines.size()
                );

        String printable =
                invoiceBuilder.build(invId, lineDetails, result);

        System.out.print(printable);

        store.save(invId, printable);

        System.out.println("Saved invoice: " + invId +
                " (lines=" + store.countLines(invId) + ")");
    }
}