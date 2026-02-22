import java.util.*;

public class InvoiceBuilder {

    public String build(String invId,
                        List<String> lineDetails,
                        PricingResult result) {

        StringBuilder out = new StringBuilder();

        out.append("Invoice# ").append(invId).append("\n");

        for (String s : lineDetails)
            out.append(s);

        out.append(String.format("Subtotal: %.2f\n", result.subtotal));
        out.append(String.format("Tax(%.0f%%): %.2f\n",
                result.taxPercent, result.tax));
        out.append(String.format("Discount: -%.2f\n", result.discount));
        out.append(String.format("TOTAL: %.2f\n", result.total));

        return out.toString();
    }
}