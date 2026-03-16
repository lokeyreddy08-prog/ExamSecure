package project;

import java.util.Map;
import java.util.Scanner;

/**
 * Orchestrates the exam flow for a single candidate:
 * question display → answer collection → scoring → result display.
 */
public class ExamEngine {
    private static final int PASS_MARK     = 6;
    private static final int DEFAULT_EXAM  = 101;

    private final QuestionBank        questionBank;
    private final StudentRecordManager recordManager;
    private final Scanner             sc;

    public ExamEngine(QuestionBank questionBank,
                      StudentRecordManager recordManager,
                      Scanner sc) {
        this.questionBank  = questionBank;
        this.recordManager = recordManager;
        this.sc            = sc;
    }

    /**
     * Runs the full exam session for the given candidate.
     * Returns the final score.
     */
    public int conductExam(Candidate candidate, String assignedProctor) {
        System.out.println("\nCandidate " + candidate.getName() + " started exam.");
        System.out.println("Assigned Proctor: " + assignedProctor);

        recordManager.initStudentRecords(candidate.getName());

        Question[] questions = questionBank.getQuestions(DEFAULT_EXAM);
        int score = 0;

        for (Question q : questions) {
            score += processQuestion(q, candidate.getName());
        }

        displayResult(candidate.getName(), score, questions.length);
        return score;
    }

    /**
     * Displays one question, reads the candidate's answer, and returns 1 for
     * a correct answer or 0 for a wrong one. Also updates logs and alerts.
     */
    private int processQuestion(Question q, String studentName) {
        q.display();
        System.out.print("Your answer (A/B/C/D): ");

        char ans = sc.nextLine().toUpperCase().charAt(0);
        recordManager.logResponse(studentName, "Q" + q.getId() + " = " + ans);
        recordManager.pushEvaluation(studentName, "Checked Q" + q.getId());

        if (q.isCorrect(ans)) {
            System.out.println("✓ Correct");
            return 1;
        } else {
            System.out.println("✗ Wrong (Correct Answer: " + q.getCorrectAnswer() + ")");
            recordManager.addAlert(studentName,
                new Alert(5, "Wrong answer for Q" + q.getId()));
            return 0;
        }
    }

    /**
     * Prints the final score and pass/fail result.
     */
    private void displayResult(String name, int score, int total) {
        System.out.println("\n===== Exam Finished =====");
        System.out.println("Candidate : " + name);
        System.out.println("Score     : " + score + " / " + total);
        System.out.println("Result    : " + (score >= PASS_MARK ? "PASS" : "FAIL"));
    }
}
