import java.util.ArrayList;
public class Progress {
    private static ArrayList<Integer> scores = new ArrayList<>();

    // adds the user's quiz score after completing a quiz
    public static void addScore(int score) {
        scores.add(score);
    }

    // method displays the progress screen
    public static void showProgress() {
        System.out.println("\n" + "MyRef Progress");
        // displays output if no uizzes are completed yet
        if (scores.size() == 0) {
            System.out.println("No quizzes completed yet");
            return;
        }

        int total = 0;
        int highScore = 0;

        for (int i = 0; i < scores.size(); i++) {
            int score = scores.get(i);
            System.out.println("Quiz " + (i+1) + ": " + score + "/5");
            total += score;

            // update the highScore if a higher score is found than score
            if (score > highScore) {
                highScore = score;
            }

        }

        // cast double to show correct avg score
        double avg = (double) total / scores.size();
        System.out.println("Total Quizzes: " + scores.size());
        System.out.println("Average Score: " + avg + "/5");
        System.out.println("Highest Score: " + highScore + "/5");
    }
}
