package nz.ac.waikato.compx202.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

public class PlayerActivity extends Activity {
    private static final String EXTRA_FINAL_SCORE =
            "nz.ac.waikato.compx202.whackamole.FINAL_SCORE";

    private EditText playerName;
    private RadioGroup avatarOptions;
    private TextView avatarError;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    static Intent createIntent(Context context, int score) {
        return new Intent(context, PlayerActivity.class).putExtra(EXTRA_FINAL_SCORE, score);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        leaderboardInstance = Leaderboard.getInstance();

        TextView playerScore = findViewById(R.id.tv_playerscore);
        playerScore.setText(getString(R.string.score_value, finalScore));

        playerName = findViewById(R.id.et_playername);
        avatarOptions = findViewById(R.id.rg_avatar);
        avatarError = findViewById(R.id.tv_avatar_error);
        avatarOptions.setOnCheckedChangeListener((group, checkedId) ->
                avatarError.setVisibility(View.GONE));
        findViewById(R.id.btn_submit).setOnClickListener(this::onclickSubmit);
    }

    public void onclickSubmit(View view) {
        String name = playerName.getText().toString().trim();
        if (name.isEmpty()) {
            playerName.requestFocus();
            playerName.setError(getString(R.string.name_required));
            return;
        }

        RadioButton selectedAvatar = findViewById(avatarOptions.getCheckedRadioButtonId());
        if (selectedAvatar == null) {
            avatarError.setVisibility(View.VISIBLE);
            return;
        }

        Player.AvatarColour colour = Player.AvatarColour.valueOf((String) selectedAvatar.getTag());
        view.setEnabled(false);
        leaderboardInstance.updateLeaderboard(new Player(name, colour, finalScore, this));
        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
