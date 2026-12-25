package nz.ac.waikato.compx202.whackamole;

import java.util.ArrayList;
import java.util.Comparator;

/** The shared top five used by the score form and the leaderboard screen. */
public class Leaderboard {
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final Leaderboard leaderboardInstance = new Leaderboard();

    private final ArrayList<Player> leaderboard = new ArrayList<>();

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // Stable sorting preserves the earlier result when the scores are tied.
        leaderboard.sort(Comparator.comparingInt(Player::getPlayerScore).reversed());
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
