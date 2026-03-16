package project;

/**
 * Represents an exam candidate.
 */
public class Candidate {
    private long id;
    private String name;
    private int examTime; // in minutes

    public Candidate(long id, String name, int examTime) {
        this.id = id;
        this.name = name;
        this.examTime = examTime;
    }

    // Getters
    public long getId()       { return id; }
    public String getName()   { return name; }
    public int getExamTime()  { return examTime; }

    @Override
    public String toString() {
        return "Candidate{id=" + id + ", name='" + name + "', examTime=" + examTime + " min}";
    }
}
