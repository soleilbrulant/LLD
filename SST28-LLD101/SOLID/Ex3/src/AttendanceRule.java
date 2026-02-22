import java.util.*;

public class AttendanceRule implements EligibilityRule {

    public void evaluate(StudentProfile s, List<String> reasons) {
        if (s.attendancePct < 75) {
            reasons.add("attendance below 75");
        }
    }
}