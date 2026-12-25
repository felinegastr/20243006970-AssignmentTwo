package nz.ac.waikato.compx202.whackamole;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Comparator;

/** The shared top five used by the score form and the leaderboard screen. */
public class Leaderboard {
    private static final String TAG = "Leaderboard";
    private static final String PREFERENCES = "leaderboard";
    private static final String TOP_SCORES = "top_scores";
    private static final String NAME = "name";
    private static final String AVATAR = "avatar";
    private static final String SCORE = "score";
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final Comparator<Player> HIGHEST_SCORE_FIRST =
            Comparator.comparingInt(Player::getPlayerScore).reversed();
    private static final Leaderboard leaderboardInstance = new Leaderboard();

    private final ArrayList<Player> leaderboard = new ArrayList<>();
    private SharedPreferences preferences;

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    void load(Context context) {
        preferences = context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE);

        JSONArray entries;
        try {
            entries = new JSONArray(preferences.getString(TOP_SCORES, "[]"));
        } catch (JSONException e) {
            Log.w(TAG, "Could not read the saved leaderboard");
            return;
        }

        for (int index = 0; index < entries.length() && leaderboard.size() < MAX_LEADERBOARD_SIZE; index++) {
            try {
                JSONObject entry = entries.getJSONObject(index);
                Player.AvatarColour colour = Player.AvatarColour.valueOf(entry.getString(AVATAR));
                leaderboard.add(new Player(entry.getString(NAME), colour, entry.getInt(SCORE), context));
            } catch (JSONException | IllegalArgumentException e) {
                Log.w(TAG, "Skipped an invalid saved score");
            }
        }
        leaderboard.sort(HIGHEST_SCORE_FIRST);
    }

    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        // Stable sorting preserves the earlier result when the scores are tied.
        leaderboard.sort(HIGHEST_SCORE_FIRST);
        if (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(MAX_LEADERBOARD_SIZE);
        }
        save();
    }

    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    private void save() {
        JSONArray entries = new JSONArray();
        for (Player player : leaderboard) {
            try {
                entries.put(new JSONObject()
                        .put(NAME, player.getPlayerName())
                        .put(AVATAR, player.getAvatarColour().name())
                        .put(SCORE, player.getPlayerScore()));
            } catch (JSONException e) {
                throw new IllegalStateException("Could not encode a score", e);
            }
        }
        preferences.edit().putString(TOP_SCORES, entries.toString()).apply();
    }
}
