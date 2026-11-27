import java.util.Scanner;
public class Rules {
    // method displays all the soccer rules based of what the user types in the
    // parameter which is the scanner.
    public static void showRules(Scanner scanner) {
        boolean run = true;

        while (run) {
            System.out.println("\n" + "Soccer Rules");
            System.out.println("1: Offside");
            System.out.println("2: Handball");
            System.out.println("3: Yellow Card");
            System.out.println("4: Red Card");
            System.out.println("5: Penalty");
            System.out.println("6: Throw in");
            System.out.println("7: Back to Main Menu");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.println("A soccer player is in an offside position if any part of their head, " +
                        "body, or feet is in the opponents' half and closer to the opponents' goal line than " +
                        "both the ball and the second-to-last opponent when a teammate plays the ball.");
            } else if (choice.equals("2")) {
                System.out.println("A soccer handball offense occurs when an outfield player (or a goalkeeper " +
                        "outside their penalty area) deliberately touches the ball with their hand or arm");
            } else if (choice.equals("3")) {
                System.out.println("An official caution issued by the referee under Law 12 of the Laws of the " +
                        "Game to warn a player, substitute, or team official for misconduct");
            } else if (choice.equals("4")) {
                System.out.println("The most severe disciplinary penalty shown by a referee under Law 12 of the " +
                        "Laws of the Game, resulting in the immediate ejection (sending-off) of a player, substitute, " +
                        "or team official.");
            } else if (choice.equals("5")) {
                System.out.println("A direct free kick taken from 12 yards (11 meters) out against only the opposing goalkeeper, " +
                        "awarded under Law 14 of the Laws of the Game when a player commits a direct free kick offense (such as a " +
                        "foul or handball) inside their own penalty area while the ball is in play.");
            } else if (choice.equals("6")) {
                System.out.println("The method of restarting play under Law 15 of the Laws of the Game when the whole ball passes " +
                        "completely over the sideline (touchline), either on the ground or in the air.");
            } else if (choice.equals("7")) {
                run = false;
            } else {
                System.out.println("Invalid! Try again");
            }
        }
    }
}
