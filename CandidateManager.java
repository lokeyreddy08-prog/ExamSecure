package project;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Handles candidate registration, the login queue, and exam-time storage.
 */
public class CandidateManager {
    private Queue<Candidate> loginQueue = new LinkedList<>();
    private HashMap<Integer, String> candidateSession = new HashMap<>();
    private HashMap<String, Integer> studentExamTimes = new HashMap<>();

    /**
     * Adds a new candidate to the login queue and records their exam time.
     */
    public void registerCandidate(long id, String name, int examTime) {
        Candidate c = new Candidate(id, name, examTime);
        loginQueue.add(c);
        studentExamTimes.put(name, examTime);
        System.out.println("Candidate added to login queue.");
    }

    /**
     * Removes and returns the next candidate from the login queue.
     * Returns null if the queue is empty.
     */
    public Candidate pollNextCandidate() {
        return loginQueue.poll();
    }

    /**
     * Returns true when no candidates are waiting to start.
     */
    public boolean isQueueEmpty() {
        return loginQueue.isEmpty();
    }

    /**
     * Marks a candidate session as ACTIVE.
     */
    public void activateSession(long candidateId) {
        candidateSession.put((int) candidateId, "ACTIVE");
    }

    /**
     * Returns the exam-time map (student name → minutes).
     */
    public HashMap<String, Integer> getStudentExamTimes() {
        return studentExamTimes;
    }
}
