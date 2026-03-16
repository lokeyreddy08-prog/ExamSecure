package project;

import java.util.Scanner;

/**
 * Entry point for the ExamSecure system.
 *
 * Responsibilities:
 *   - Wires together all manager/service objects
 *   - Presents the main menu
 *   - Delegates every action to the appropriate class
 */
public class ExamSecure {

    // ------------------------------------------------------------------ //
    //  Collaborators                                                       //
    // ------------------------------------------------------------------ //
    private final Scanner             sc               = new Scanner(System.in);
    private final QuestionBank        questionBank     = new QuestionBank();
    private final CandidateManager    candidateManager = new CandidateManager();
    private final ProctorManager      proctorManager   = new ProctorManager();
    private final StudentRecordManager recordManager   = new StudentRecordManager();
    private final ExamEngine          examEngine       = new ExamEngine(questionBank, recordManager, sc);
    private final ReportService       reportService    = new ReportService(recordManager, candidateManager);

    // ------------------------------------------------------------------ //
    //  Startup                                                             //
    // ------------------------------------------------------------------ //

    public void start() {
        questionBank.initialize();
        runMenuLoop();
    }

    // ------------------------------------------------------------------ //
    //  Menu Loop                                                           //
    // ------------------------------------------------------------------ //

    private void runMenuLoop() {
        while (true) {
            printMenu();
            int choice = readIntChoice();
            handleMenuChoice(choice);
        }
    }

    private void printMenu() {
        System.out.println("\n===== ExamSecure System =====");
        System.out.println("1. Register Candidate");
        System.out.println("2. Start Exam");
        System.out.println("3. View Response Logs");
        System.out.println("4. Undo Evaluation");
        System.out.println("5. Show Proctor Alerts");
        System.out.println("6. Sort Exam Times");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }

    private int readIntChoice() {
        int choice = sc.nextInt();
        sc.nextLine();  // consume newline
        return choice;
    }

    private void handleMenuChoice(int choice) {
        switch (choice) {
            case 1: registerCandidate(); break;
            case 2: startExam();         break;
            case 3: reportService.viewLogs();       break;
            case 4: undoEvaluation();    break;
            case 5: reportService.showAlerts();     break;
            case 6: reportService.sortExamTimes();  break;
            case 7: System.exit(0);
            default: System.out.println("Invalid choice. Please try again.");
        }
    }

    // ------------------------------------------------------------------ //
    //  Action Handlers                                                     //
    // ------------------------------------------------------------------ //

    /**
     * Reads candidate details from the console and registers them.
     */
    private void registerCandidate() {
        System.out.print("Enter Candidate ID   : ");
        long id = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Candidate Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Exam Time (min): ");
        int time = sc.nextInt();
        sc.nextLine();

        candidateManager.registerCandidate(id, name, time);
    }

    /**
     * Pops the next candidate from the login queue and starts their exam.
     */
    private void startExam() {
        if (candidateManager.isQueueEmpty()) {
            System.out.println("No candidates waiting.");
            return;
        }
        Candidate candidate = candidateManager.pollNextCandidate();
        candidateManager.activateSession(candidate.getId());

        String proctor = proctorManager.assignNextProctor();
        examEngine.conductExam(candidate, proctor);
    }

    /**
     * Reads a student name and undoes their last evaluated question.
     */
    private void undoEvaluation() {
        System.out.print("Enter Student Name for Undo: ");
        String name = sc.nextLine();

        if (!recordManager.hasEvaluationStack(name)) {
            System.out.println("No evaluation found for: " + name);
            return;
        }
        String action = recordManager.undoLastEvaluation(name);
        if (action == null) {
            System.out.println("Nothing to undo.");
        } else {
            System.out.println("Undo for " + name + ": " + action);
        }
    }

    // ------------------------------------------------------------------ //
    //  Main                                                                //
    // ------------------------------------------------------------------ //

    public static void main(String[] args) {
        new ExamSecure().start();
    }
}
