package nz.ac.waikato.compx202.whackamole;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class PlayerActivity extends Activity {
    private static final String EXTRA_FINAL_SCORE =
            "nz.ac.waikato.compx202.whackamole.FINAL_SCORE";

    static Intent createIntent(Context context, int score) {
        return new Intent(context, PlayerActivity.class).putExtra(EXTRA_FINAL_SCORE, score);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        int finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        TextView playerScore = findViewById(R.id.tv_playerscore);
        playerScore.setText(getString(R.string.score_value, finalScore));
    }
}
