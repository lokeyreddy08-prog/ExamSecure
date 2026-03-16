package project;

import java.util.HashMap;

/**
 * Manages the bank of exam questions, organized by exam ID.
 */
public class QuestionBank {
    private HashMap<Integer, Question[]> examQuestions = new HashMap<>();

    /**
     * Loads the default set of questions under exam ID 101.
     */
    public void initialize() {
        Question[] questions = new Question[10];

        questions[0] = new Question(1,  "What does CPU stand for?",
            "Central Process Unit", "Central Processing Unit",
            "Computer Processing Unit", "Control Processing Unit", 'B');

        questions[1] = new Question(2,  "Which keyword is used to inherit a class in Java?",
            "this", "super", "extends", "implements", 'C');

        questions[2] = new Question(3,  "Which method is the entry point of a Java program?",
            "start()", "main()", "run()", "init()", 'B');

        questions[3] = new Question(4,  "Which data structure follows the LIFO principle?",
            "Queue", "Stack", "Array", "Tree", 'B');

        questions[4] = new Question(5,  "Which package contains the Scanner class?",
            "java.lang", "java.util", "java.io", "java.net", 'B');

        questions[5] = new Question(6,  "Which company originally developed Java?",
            "Microsoft", "Google", "Sun Microsystems", "IBM", 'C');

        questions[6] = new Question(7,  "Which keyword is used to create an object?",
            "make", "object", "create", "new", 'D');

        questions[7] = new Question(8,  "Java supports which programming style?",
            "Procedural only", "Object Oriented", "Functional only", "None", 'B');

        questions[8] = new Question(9,  "Which operator is used for comparison?",
            "=", "==", "!=", ">", 'B');

        questions[9] = new Question(10, "Which keyword stops a loop?",
            "exit", "break", "return", "stop", 'B');

        examQuestions.put(101, questions);
    }

    /**
     * Returns the questions for the given exam ID, or null if not found.
     */
    public Question[] getQuestions(int examId) {
        return examQuestions.get(examId);
    }

    /**
     * Registers a custom question set under a new exam ID.
     */
    public void addExam(int examId, Question[] questions) {
        examQuestions.put(examId, questions);
    }
}
