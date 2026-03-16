package project;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;

/**
 * Manages per-student response logs, evaluation stacks, and alert queues.
 */
public class StudentRecordManager {
    private HashMap<String, LinkedList<String>>     responseLogs      = new HashMap<>();
    private HashMap<String, Stack<String>>          evaluationStacks  = new HashMap<>();
    private HashMap<String, PriorityQueue<Alert>>   studentAlerts     = new HashMap<>();

    // ------------------------------------------------------------------ //
    //  Initialisation                                                      //
    // ------------------------------------------------------------------ //

    /**
     * Creates empty records for a student if they do not exist yet.
     */
    public void initStudentRecords(String studentName) {
        responseLogs.putIfAbsent(studentName,     new LinkedList<>());
        evaluationStacks.putIfAbsent(studentName, new Stack<>());
        studentAlerts.putIfAbsent(studentName,    new PriorityQueue<>());
    }

    // ------------------------------------------------------------------ //
    //  Response Logs                                                       //
    // ------------------------------------------------------------------ //

    /**
     * Appends an answer log entry for the given student.
     */
    public void logResponse(String studentName, String logEntry) {
        responseLogs.get(studentName).add(logEntry);
    }

    /**
     * Prints all response logs to the console.
     */
    public void displayAllLogs() {
        if (responseLogs.isEmpty()) {
            System.out.println("No logs available.");
            return;
        }
        System.out.println("\n===== Response Logs =====");
        for (String student : responseLogs.keySet()) {
            System.out.println("\nStudent: " + student);
            for (String log : responseLogs.get(student)) {
                System.out.println("   " + log);
            }
        }
    }

    /**
     * Returns true when no logs have been recorded yet.
     */
    public boolean isLogsEmpty() {
        return responseLogs.isEmpty();
    }

    // ------------------------------------------------------------------ //
    //  Evaluation Stack (undo support)                                    //
    // ------------------------------------------------------------------ //

    /**
     * Pushes a checked-question marker onto the student's evaluation stack.
     */
    public void pushEvaluation(String studentName, String action) {
        evaluationStacks.get(studentName).push(action);
    }

    /**
     * Pops (undoes) the last evaluation step for the given student.
     * Returns the action string, or null if nothing is left to undo.
     */
    public String undoLastEvaluation(String studentName) {
        if (!evaluationStacks.containsKey(studentName)) return null;
        Stack<String> stack = evaluationStacks.get(studentName);
        if (stack.isEmpty()) return null;
        return stack.pop();
    }

    /**
     * Returns true when the student has an evaluation stack on record.
     */
    public boolean hasEvaluationStack(String studentName) {
        return evaluationStacks.containsKey(studentName);
    }

    // ------------------------------------------------------------------ //
    //  Alerts                                                              //
    // ------------------------------------------------------------------ //

    /**
     * Adds an alert for the given student.
     */
    public void addAlert(String studentName, Alert alert) {
        studentAlerts.get(studentName).add(alert);
    }

    /**
     * Drains and prints all alerts for every student, ordered by severity.
     */
    public void displayAllAlerts() {
        if (studentAlerts.isEmpty()) {
            System.out.println("No alerts.");
            return;
        }
        for (String student : studentAlerts.keySet()) {
            System.out.println("\nAlerts for " + student + ":");
            PriorityQueue<Alert> pq = studentAlerts.get(student);
            while (!pq.isEmpty()) {
                System.out.println("  " + pq.poll());
            }
        }
    }
}
