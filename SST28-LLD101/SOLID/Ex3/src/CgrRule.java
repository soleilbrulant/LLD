import java.util.*;

public class CgrRule implements EligibilityRule {

    public void evaluate(StudentProfile s, List<String> reasons) {
        if (s.cgr < 8.0) {
            reasons.add("CGR below 8.0");
        }
    }
}