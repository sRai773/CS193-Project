import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // create the scanner for user input.
        Scanner scanner = new Scanner(System.in);
        boolean run = true;

        // use while loop to keep generating menu until user exits.
        while (run) {
            System.out.println("\n" + "Welcome to MyRef");
            System.out.println("1: Rules Guide");
            System.out.println("2: Practice");
            System.out.println("3: Quiz");
            System.out.println("4: Progress");
            System.out.println("5: Exit");

            // use string input to avoid problems.
            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                // direct the user to the Rules class when clicked 1.
                Rules.showRules(scanner);
            } else if (choice.equals("2")) {
                // direct the user to the Practice class when clicked 2.
                Practice.practiceQuestions(scanner);
            } else if (choice.equals("3")) {
                // direct the user to the Quiz class when clicked 3.
                Quiz.showQuiz(scanner);
            } else if (choice.equals("4")) {
                // direct the user to the Progress class when clicked 4.
                Progress.showProgress();
            } else if (choice.equals("5")) {
                run = false;
                System.out.println("Thank you for using MyRef!");
            } else {
                System.out.println("Invalid! Try again.");
            }
        }

        scanner.close();
    }
}
