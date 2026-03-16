package project;

/**
 * Manages the pool of proctors and round-robin assignment to candidates.
 */
public class ProctorManager {
    private String[] proctors = {"ProctorA", "ProctorB", "ProctorC"};
    private int proctorIndex = 0;

    /**
     * Returns the next available proctor using round-robin selection.
     */
    public String assignNextProctor() {
        String proctor = proctors[proctorIndex];
        proctorIndex = (proctorIndex + 1) % proctors.length;
        return proctor;
    }

    /**
     * Returns the full list of proctor names.
     */
    public String[] getProctors() {
        return proctors;
    }
}
