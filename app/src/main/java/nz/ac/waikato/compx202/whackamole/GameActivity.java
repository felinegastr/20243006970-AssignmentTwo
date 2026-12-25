package nz.ac.waikato.compx202.whackamole;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;

import java.util.ArrayList;

public class GameActivity extends Activity {
    private static final int[] MOLE_VIEW_IDS = {
        R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
        R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
        R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
    };

    private GameLogic gameLogic;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        ArrayList<ImageView> moleViews = new ArrayList<>(MOLE_VIEW_IDS.length);
        for (int id : MOLE_VIEW_IDS) {
            moleViews.add(findViewById(id));
        }

        gameLogic = new GameLogic(this, moleViews, findViewById(R.id.tv_score_text),
                findViewById(R.id.tv_timer_text), this::showPlayer);
        if (savedInstanceState != null) {
            gameLogic.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        gameLogic.startGame();
    }

    @Override
    protected void onStop() {
        gameLogic.stopGame();
        super.onStop();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        gameLogic.saveState(outState);
    }

    private void showPlayer(int score) {
        if (!isFinishing()) {
            startActivity(PlayerActivity.createIntent(this, score));
            finish();
        }
    }
}
