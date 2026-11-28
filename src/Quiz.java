import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class Quiz {
    public static void showQuiz(Scanner scanner) {
        ArrayList<Integer> questions = new ArrayList<>();
        Random random = new Random();
        int score = 0;

        // for loop creates an Arraylist with 5 questions
        for (int i = 0; i <= 5; i++) {
            questions.add(i);
        }

        System.out.println("MyRef Quiz");

        while (questions.size() > 0) {
            // I wanted the quiz to have randomized questions unlike the same 5 questions every time
            // that's why I chose to include the random method in my work.
            int id = random.nextInt(questions.size());
            // remove the already done questions so the user isn't doing the same question again in the
            // same quiz session.
            int problem = questions.remove(id);

            if (problem == 1) {
                System.out.println("Is being in an offside position a foul?");
                System.out.println("1. Yes");
                System.out.println("2. No");

                if (checkAnswer(scanner, "2",
                        "The player must become involved in active play.")) {
                    // if write increment the score by 1
                    score++;
                }
            } else if (problem == 2) {
                System.out.println("What is the outcome of handball outside the pen area?");
                System.out.println("1. Free kick");
                System.out.println("2. Throw in");

                if (checkAnswer(scanner, "1",
                        "Handball causes a free kick.")) {
                    score++;
                }
            } else if (problem == 3) {
                System.out.println("What happens when a player gets 2 yellow cards?");
                System.out.println("1. Warning");
                System.out.println("2. Player sent off");

                if (checkAnswer(scanner, "2",
                        "Two yellow cards lead to an automatic red card.")) {
                    score++;
                }
            } else if (problem == 4) {
                System.out.println("What happens when the defender commits a foul in their own pen area?");
                System.out.println("1. Pen kick");
                System.out.println("2. Goal kick");

                if (checkAnswer(scanner, "1",
                        "A foul in the pen area is a penalty kick.")) {
                    score++;
                }
            } else if (problem == 5) {
                System.out.println("What happens when the whole soccer ball crosses the touchline?");
                System.out.println("1. Goal kick");
                System.out.println("2. Throw in");

                if (checkAnswer(scanner, "2",
                        "A throw in is awarded when the whole ball crosses the touchline.")) {
                    score++;
                }
            }
        }

        // display the scores so it's easier to display in the progress screen
        System.out.println("\n" + "Quiz results");
        System.out.println("Score" + score + "/5 - Percent: " + (score*100)/5 + "%");
        // add this line to deliver all the scores from the quiz section to the progress screen.
        Progress.addScore(score);
    }

    // function returns a boolean rather than void so I can use it to call questions in my checkQuiz method.
    public static boolean checkAnswer(Scanner scanner, String correctAnswer, String feedback ) {
        System.out.println("Enter your answer: ");
        String answer = scanner.nextLine();

        while (!answer.equals("1") && !answer.equals("2")) {
            System.out.println("Enter a valid answer!");
            answer = scanner.nextLine();
        }

        if (answer.equals(correctAnswer)) {
            System.out.println("Correct");
            System.out.println(feedback);
            return true;
        } else {
            System.out.println("Incorrect");
            System.out.println(feedback);
            return false;
        }
    }
}
