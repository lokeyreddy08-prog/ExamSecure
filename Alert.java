package project;

/**
 * Represents a proctor alert for a student.
 * Higher severity alerts are polled first (max-heap via Comparable).
 */
public class Alert implements Comparable<Alert> {
    private int severity;
    private String message;

    public Alert(int severity, String message) {
        this.severity = severity;
        this.message = message;
    }

    // Getters
    public int getSeverity()   { return severity; }
    public String getMessage() { return message; }

    /**
     * Orders alerts so that higher severity comes first in a PriorityQueue.
     */
    @Override
    public int compareTo(Alert other) {
        return other.severity - this.severity; // descending order
    }

    @Override
    public String toString() {
        return "Severity " + severity + " : " + message;
    }
}
