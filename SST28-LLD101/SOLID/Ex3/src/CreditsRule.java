import java.util.*;

public class CreditsRule implements EligibilityRule {

    public void evaluate(StudentProfile s, List<String> reasons) {
        if (s.earnedCredits < 20) {
            reasons.add("credits below 20");
        }
    }
}