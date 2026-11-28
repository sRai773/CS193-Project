import java.util.Scanner;
public class Practice {
    public static void practiceQuestions(Scanner scanner) {
        boolean run = true;

        while (run) {
            System.out.println("\n" + "Practice Questions");
            System.out.println("1: Offside questions");
            System.out.println("2: Handball questions");
            System.out.println("3: Yellow Card questions");
            System.out.println("4: Penalty questions");
            System.out.println("5: Back to Main Menu");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.println("A player is in an offside position" +
                            "System.out.println(but does not interfere with play.");
                System.out.println("1. Call offside");
                System.out.println("2. Continue playing");
                checkAnswer(scanner, "2",
                        "Being in an offside position alone is not an offense.");
            } else if (choice.equals("2")) {
                System.out.println("A defender deliberately stops" +
                        "the ball with their hand outside the penalty area.");
                System.out.println("1. Award a direct free kick");
                System.out.println("2. Continue playing");
                checkAnswer(scanner, "1",
                        "Deliberate handball is a direct free kick offense.");
            } else if (choice.equals("3")) {
                System.out.println("A player keeps arguing with a referee.");
                System.out.println("1. Keep the game going.");
                System.out.println("2. Give player a yellow card.");
                checkAnswer(scanner, "2",
                        "Arguing with ref can give you a yellow card.");
            } else if (choice.equals("4")) {
                System.out.println("A player causes another player to fall down."
                            + "inside his own penalty box.");
                System.out.println("1. Give the player a penalty kick.");
                System.out.println("2. Give a goal kick.");
                checkAnswer(scanner, "1",
                        "A direct foul in the penalty kick causes a penalty kick.");

            } else if (choice.equals("5")) {
                run = false;
            } else {
                System.out.println("Invalid! Try again");
            }
        }
    }

    public static void checkAnswer(Scanner scanner, String correctAnswer, String feedback) {
        System.out.println("Enter your answer: ");
        String answer = scanner.nextLine();

        while (!answer.equals("1") && !answer.equals("2")) {
            System.out.println("Enter a valid answer!");
            answer = scanner.nextLine();
        }

        if (answer.equals(correctAnswer)) {
            System.out.println("Correct");
        } else {
            System.out.println("Incorrect");
        }

        System.out.println(feedback);
    }
}
