import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class Quiz {
    public static void showQuiz(Scanner scanner) {
        ArrayList<Integer> questions = new ArrayList<>();
        Random random = new Random();
        int score = 0;

        System.out.println("MyRef Quiz");

        // added the difficulty scanner question for the user
        System.out.println("\n" + "Quiz Difficulty");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        System.out.println("4. Return to Main Menu");
        System.out.println("Enter your choice: ");

        String difficulty = scanner.nextLine();

        // keep asking question until user plugs in actual answer choice
        while (!difficulty.equals("1") && !difficulty.equals("2")
                && !difficulty.equals("3") && !difficulty.equals("4")) {
            System.out.println("Invalid choice. Try again.");
            difficulty = scanner.nextLine();
        }

        // return back to the main menu
        if (difficulty.equals("4")) {
            return;
        }

        // for loop creates an Arraylist with 15 different questions
        // based off the difficulty picked by the user
        if (difficulty.equals("1")) {
            for (int i = 1; i <= 5; i++) {
                questions.add(i);
            }
        } else if (difficulty.equals("2")) {
            for (int i = 6; i <= 10; i++) {
                questions.add(i);
            }
        } else if (difficulty.equals("3")) {
            for (int i = 11; i <= 15; i++) {
                questions.add(i);
            }
        }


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
                    // if right increment the score by 1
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
              // Start of the medium difficulty questions
            } else if (problem == 6) {
            System.out.println("Can a player be offside directly from a throw in?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            if (checkAnswer(scanner, "2",
                    "There is no offside directly from a throw in.")) {
                score++;
            }

        } else if (problem == 7) {
            System.out.println("Can a goal be scored directly from a corner kick against the opposing team?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            if (checkAnswer(scanner, "1",
                    "A goal can be scored directly from a corner kick.")) {
                score++;
            }

        } else if (problem == 8) {
            System.out.println("Can a goalkeeper handle a ball directly kicked to them by a teammate?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            if (checkAnswer(scanner, "2",
                    "The goalkeeper cannot handle a direct kick from a teammate.")) {
                score++;
            }

        } else if (problem == 9) {
            System.out.println("Does the entire ball need to cross the goal line for a goal?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            if (checkAnswer(scanner, "1",
                    "The entire ball must cross the goal line between the posts and under the crossbar.")) {
                score++;
            }

        } else if (problem == 10) {
            System.out.println("Can a player be offside in their own half?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            if (checkAnswer(scanner, "2",
                    "A player cannot be in an offside position in their own half.")) {
                score++;
            }
          // start of all the difficult difficulty questions
        } else if (problem == 11) {
                System.out.println("A player scores directly from an indirect free kick. What is the decision?");
                System.out.println("1. Goal");
                System.out.println("2. Goal kick");

                if (checkAnswer(scanner, "2",
                        "An indirect free kick must touch another player before entering the opposing goal.")) {
                    score++;
                }

            } else if (problem == 12) {
                System.out.println("A player takes a penalty kick and touches the ball again before another player touches it. What happens?");
                System.out.println("1. Free kick for a second touch with the foot");
                System.out.println("2. Another penalty kick");

                if (checkAnswer(scanner, "1",
                        "The penalty taker cannot deliberately play the ball again before another player touches it.")) {
                    score++;
                }

            } else if (problem == 13) {
                System.out.println("A defender commits a foul, but the attacking team has a clear advantage. What can the referee do?");
                System.out.println("1. Stop play immediately");
                System.out.println("2. Allow play to continue");

                if (checkAnswer(scanner, "2",
                        "The referee can apply advantage when continuing play benefits the fouled team.")) {
                    score++;
                }

            } else if (problem == 14) {
                System.out.println("A player throws the ball directly into the opposing goal from a throw-in. What happens?");
                System.out.println("1. Goal kick");
                System.out.println("2. Goal");

                if (checkAnswer(scanner, "1",
                        "A goal cannot be scored directly from a throw-in.")) {
                    score++;
                }

            } else if (problem == 15) {
                System.out.println("Can a referee change a decision after play has already restarted?");
                System.out.println("1. Yes");
                System.out.println("2. No");

                if (checkAnswer(scanner, "2",
                        "A referee cannot change a decision once play has restarted.")) {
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
