package project;

import java.util.Map;

/**
 * Provides reporting utilities: exam-time sorting, log display, and alert display.
 */
public class ReportService {
    private final StudentRecordManager recordManager;
    private final CandidateManager     candidateManager;

    public ReportService(StudentRecordManager recordManager,
                         CandidateManager candidateManager) {
        this.recordManager    = recordManager;
        this.candidateManager = candidateManager;
    }

    /**
     * Displays all stored response logs to the console.
     */
    public void viewLogs() {
        recordManager.displayAllLogs();
    }

    /**
     * Displays all proctor alerts (highest severity first) to the console.
     */
    public void showAlerts() {
        recordManager.displayAllAlerts();
    }

    /**
     * Prints candidate exam times sorted in ascending order.
     */
    public void sortExamTimes() {
        Map<String, Integer> times = candidateManager.getStudentExamTimes();
        if (times.isEmpty()) {
            System.out.println("No students registered for sorting.");
            return;
        }
        System.out.println("\n===== Sorted Exam Times by Student =====");
        times.entrySet()
             .stream()
             .sorted(Map.Entry.comparingByValue())
             .forEach(e -> System.out.println(
                 "Student: " + e.getKey() + " - Time: " + e.getValue() + " min"));
    }
}
