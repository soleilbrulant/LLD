public class MaxLengthPolicy implements ContentPolicy {

    private final int max;

    public MaxLengthPolicy(int max) {
        this.max = max;
    }

    public void validate(ExportRequest req) {
        if (req.body != null && req.body.length() > max) {
            throw new IllegalArgumentException(
                "PDF cannot handle content > " + max + " chars"
            );
        }
    }
}