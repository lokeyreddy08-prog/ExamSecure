package project;

/**
 * Represents a multiple-choice exam question.
 */
public class Question {
    private int id;
    private String text;
    private String optionA, optionB, optionC, optionD;
    private char correctAnswer;

    public Question(int id, String text, String a, String b, String c, String d, char correct) {
        this.id = id;
        this.text = text;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctAnswer = correct;
    }

    // Getters
    public int getId()           { return id; }
    public String getText()      { return text; }
    public String getOptionA()   { return optionA; }
    public String getOptionB()   { return optionB; }
    public String getOptionC()   { return optionC; }
    public String getOptionD()   { return optionD; }
    public char getCorrectAnswer() { return correctAnswer; }

    /**
     * Displays the question and its options to the console.
     */
    public void display() {
        System.out.println("\nQ" + id + ": " + text);
        System.out.println("A. " + optionA);
        System.out.println("B. " + optionB);
        System.out.println("C. " + optionC);
        System.out.println("D. " + optionD);
    }

    /**
     * Checks whether the provided answer is correct.
     */
    public boolean isCorrect(char answer) {
        return Character.toUpperCase(answer) == correctAnswer;
    }
}
