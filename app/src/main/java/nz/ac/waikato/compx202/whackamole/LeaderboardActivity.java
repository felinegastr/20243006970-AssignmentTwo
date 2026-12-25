package nz.ac.waikato.compx202.whackamole;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class LeaderboardActivity extends Activity {
    // Each group identifies the container, avatar, name and score for one rank.
    private static final int[][] ROW_IDS = {
        {R.id.leaderboard_row1, R.id.iv_leaderboard_avatar1, R.id.tv_leaderboard_name1, R.id.tv_leaderboard_score1},
        {R.id.leaderboard_row2, R.id.iv_leaderboard_avatar2, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_score2},
        {R.id.leaderboard_row3, R.id.iv_leaderboard_avatar3, R.id.tv_leaderboard_name3, R.id.tv_leaderboard_score3},
        {R.id.leaderboard_row4, R.id.iv_leaderboard_avatar4, R.id.tv_leaderboard_name4, R.id.tv_leaderboard_score4},
        {R.id.leaderboard_row5, R.id.iv_leaderboard_avatar5, R.id.tv_leaderboard_name5, R.id.tv_leaderboard_score5}
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();
        findViewById(R.id.tv_empty_leaderboard).setVisibility(players.isEmpty() ? View.VISIBLE : View.GONE);

        for (int index = 0; index < players.size(); index++) {
            showPlayer(ROW_IDS[index], players.get(index));
        }
    }

    private void showPlayer(int[] row, Player player) {
        ImageView avatar = findViewById(row[1]);
        avatar.setImageDrawable(player.getPlayerAvatar());
        avatar.setContentDescription(player.getAvatarDescription(this));

        TextView name = findViewById(row[2]);
        name.setText(getString(R.string.leaderboard_name, player.getPlayerName()));

        TextView score = findViewById(row[3]);
        score.setText(getString(R.string.leaderboard_score, player.getPlayerScore()));

        findViewById(row[0]).setVisibility(View.VISIBLE);
    }
}
