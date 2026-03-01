package utils;

import model.GradeScale;
import model.GradeScale.GradeInfo;
import model.Mark;

import java.util.List;

/**
 * Grade helpers: predefined scales and GPA calculation (supports weighted credits).
 */
public class GradeCalculator {

    /**
     * Returns a default (standard) grading scale:
     *  >= 90 -> A (4.0)
     *  >= 80 -> B (3.0)
     *  >= 70 -> C (2.0)
     *  >= 60 -> D (1.0)
     *  <  60 -> F (0.0)
     */
    public static GradeScale defaultScale() {
        GradeScale s = new GradeScale("Default (A-F)");
        // Add thresholds in descending order of percent
        s.addThreshold(90, "A", 4.0);
        s.addThreshold(80, "B", 3.0);
        s.addThreshold(70, "C", 2.0);
        s.addThreshold(60, "D", 1.0);
        s.addThreshold(0,  "F", 0.0);
        return s;
    }

    /**
     * Another example scale (A+ to F).
     */
    public static GradeScale plusScale() {
        GradeScale s = new GradeScale("A+ Scale");
        s.addThreshold(90, "A+", 4.0);
        s.addThreshold(85, "A", 4.0);
        s.addThreshold(80, "A-", 3.7);
        s.addThreshold(75, "B+", 3.3);
        s.addThreshold(70, "B", 3.0);
        s.addThreshold(65, "C+", 2.5);
        s.addThreshold(60, "C", 2.0);
        s.addThreshold(50, "D", 1.0);
        s.addThreshold(0,  "F", 0.0);
        return s;
    }

    /**
     * Calculate percent for a Mark object (marks/maxMarks*100).
     */
    public static double percentFor(Mark m) {
        if (m == null) return 0.0;
        if (m.getMaxMarks() <= 0) return 0.0;
        return (m.getMarks() * 100.0) / m.getMaxMarks();
    }

    /**
     * Given a list of marks (for a student for a semester), calculate weighted GPA:
     * GPA = sum(gradePoint * credit) / sum(credit)
     * If credit values are missing or <= 0, they default to 1.0
     */
    public static double calculateGPA(List<Mark> marks, GradeScale scale) {
        if (marks == null || marks.isEmpty()) return 0.0;
        double totalWeightedPoints = 0.0;
        double totalCredits = 0.0;
        for (Mark m : marks) {
            double pct = percentFor(m);
            GradeInfo gi = scale.getGradeForPercent(pct);
            double credit = (m.getCredit() <= 0.0) ? 1.0 : m.getCredit();
            totalWeightedPoints += gi.getPoint() * credit;
            totalCredits += credit;
        }
        if (totalCredits == 0.0) return 0.0;
        return totalWeightedPoints / totalCredits;
    }

    /**
     * Convert a single Mark into a displayable GradeResult map:
     * keys: percent (Double), letter (String), point (Double)
     */
    public static java.util.Map<String, Object> gradeForMark(Mark m, GradeScale scale) {
        double pct = percentFor(m);
        GradeInfo gi = scale.getGradeForPercent(pct);
        java.util.HashMap<String, Object> map = new java.util.HashMap<>();
        map.put("percent", pct);
        map.put("letter", gi.getLetter());
        map.put("point", gi.getPoint());
        return map;
    }
}
