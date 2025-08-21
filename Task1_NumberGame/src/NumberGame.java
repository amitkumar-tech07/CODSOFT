
import java.util.*;

public class NumberGame {
    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        System.out.println("🎯 Welcome to Number Guess!");
        System.out.println("Rule: Guess a number between " + MIN + " and " + MAX + ". You get " + MAX_ATTEMPTS + " attempts per round.\n");

        try (Scanner sc = new Scanner(System.in)) {
            int roundsPlayed = 0;
            int roundsWon = 0;

            while (true) {
                roundsPlayed++;
                boolean won = playSingleRound(sc);
                if (won) roundsWon++;

                System.out.print("\nPlay another round? (y/n): ");
                String choice = sc.next().trim().toLowerCase();
                if (!choice.equals("y")) {
                    break;
                }
                System.out.println();
            }

            System.out.println("\n📊 Session Summary");
            System.out.println("- Rounds played: " + roundsPlayed);
            System.out.println("- Rounds won   : " + roundsWon);
            int score = roundsWon * 100 - (roundsPlayed - roundsWon) * 20;
            System.out.println("- Score        : " + score);
            System.out.println("Thanks for playing! 👋");
        }
    }

    private static boolean playSingleRound(Scanner sc) {
        int target = new Random().nextInt(MAX - MIN + 1) + MIN;
        // Uncomment for testing:
        // System.out.println("[debug] target=" + target);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            int guess = readInt(sc, "Attempt " + attempt + "/" + MAX_ATTEMPTS + " — Enter your guess: ", MIN, MAX);

            if (guess == target) {
                System.out.println("✅ Correct! You nailed it in " + attempt + " attempt(s).");
                return true;
            } else if (guess < target) {
                System.out.println("⬆️ Too low!");
            } else {
                System.out.println("⬇️ Too high!");
            }
        }
        System.out.println("❌ Out of attempts. The number was: " + target);
        return false;
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.next().trim();
            try {
                int val = Integer.parseInt(raw);
                if (val < min || val > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Not a valid integer. Try again.");
            }
        }
    }
}
