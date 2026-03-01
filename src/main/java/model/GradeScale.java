package model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a grading scale. Thresholds are percent -> {letter, point}
 * Stored in descending order of threshold percent.
 */
public class GradeScale {
    private String name;
    // threshold -> {letter, point}
    private final LinkedHashMap<Integer, GradeInfo> thresholds = new LinkedHashMap<>();

    public GradeScale(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addThreshold(int percentThreshold, String letter, double point) {
        thresholds.put(percentThreshold, new GradeInfo(letter, point));
    }

    /**
     * Find the GradeInfo for given percent (0-100).
     */
    public GradeInfo getGradeForPercent(double percent) {
        for (Map.Entry<Integer, GradeInfo> e : thresholds.entrySet()) {
            if (percent >= e.getKey()) {
                return e.getValue();
            }
        }
        // fallback: lowest grade (last entry)
        GradeInfo last = null;
        for (GradeInfo gi : thresholds.values()) last = gi;
        return last != null ? last : new GradeInfo("F", 0.0);
    }

    public static class GradeInfo {
        private final String letter;
        private final double point;
        public GradeInfo(String letter, double point) { this.letter = letter; this.point = point; }
        public String getLetter() { return letter; }
        public double getPoint() { return point; }
    }
}
