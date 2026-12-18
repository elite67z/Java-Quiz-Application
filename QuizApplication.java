import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. Which language is used for Android development?",
            "2. Which company developed Java?",
            "3. Which symbol ends a Java statement?",
            "4. Which keyword creates a class?",
            "5. Which method is the entry point of Java?"
        };

        String[][] options = {
            {"A. Python", "B. Java", "C. HTML", "D. CSS"},
            {"A. Microsoft", "B. Google", "C. Sun Microsystems", "D. Apple"},
            {"A. :", "B. .", "C. ;", "D. ,"},
            {"A. class", "B. create", "C. object", "D. define"},
            {"A. start()", "B. main()", "C. run()", "D. begin()"}
        };

        char[] answers = {'B', 'C', 'C', 'A', 'B'};

        int score = 0;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n================================");
        System.out.println("           QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.length - score));
        System.out.println("Final Score: " + score + "/" + questions.length);

        System.out.println("================================");

        sc.close();
    }
}