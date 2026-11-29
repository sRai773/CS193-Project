import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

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

        // goes through all the completed scores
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

    // displays a visual graph through the quiz results
    public static void showGraph() {
        // creates a seperate frame so the user can see a
        // visual graph called MyRef Progress
        JFrame frame = new JFrame("MyRef Progress");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            // method implemented from my CS180 course
            // which draws the JPanel visual in the JPAnel
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);

                // draws a bar for each quiz
                for (int i = 0; i < scores.size(); i++) {
                    int height = scores.get(i) * 40;
                    int x = 25 + i * 60;

                    g.setColor(Color.BLUE);
                    g.fillRect(x, 200 - height, 40, height);

                    // displays the quiz# and %
                    g.setColor(Color.BLACK);
                    g.drawString("Quiz " + (i +1), x,250);
                    g.drawString(scores.get(i)* 20 + "%", x,200 - height);
                }
            }
        };
        // add the panel to the frame
        frame.add(panel);
        // makes sure we can see the graph created
        frame.setVisible(true);
    }
}
