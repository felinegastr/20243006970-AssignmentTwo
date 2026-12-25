package nz.ac.waikato.compx202.whackamole;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;
import java.util.function.IntConsumer;

public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1_000L;
    private static final long GAME_DURATION = 30_000L;
    private static final long TIMER_TICK = 1_000L;
    private static final int NO_MOLE = -1;
    private static final String STATE_SCORE = "game.score";
    private static final String STATE_DEADLINE = "game.deadline";

    private final Context context;
    private final ArrayList<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final IntConsumer onGameFinished;
    private final Random random = new Random();
    private final Handler moleHandler = new Handler(Looper.getMainLooper());
    private final Runnable moleRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline) {
                return;
            }

            int nextIndex = random.nextInt(moles.size());
            while (nextIndex == currentMoleIndex) {
                nextIndex = random.nextInt(moles.size());
            }
            hideMole();
            showMole(nextIndex);
            moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
        }
    };

    private CountDownTimer gameTimer;
    private long deadline;
    private int currentScore;
    private int currentMoleIndex = NO_MOLE;
    private boolean isGameRunning;

    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText,
                     TextView timerText, IntConsumer onGameFinished) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.onGameFinished = onGameFinished;

        for (int index = 0; index < moleViews.size(); index++) {
            Mole mole = new Mole(index, moleViews.get(index));
            mole.getImageView().setOnClickListener(view -> whackMole(mole));
            moles.add(mole);
        }
    }

    public void startGame() {
        if (isGameRunning) {
            return;
        }

        // Keep the same 30-second deadline if the Activity stops and later returns.
        if (deadline == 0) {
            deadline = SystemClock.elapsedRealtime() + GAME_DURATION;
        }
        isGameRunning = true;
        updateScoreText();
        startTimer();
        if (isGameRunning) {
            startMoleLoop();
        }
    }

    public void startTimer() {
        if (!isGameRunning || gameTimer != null) {
            return;
        }

        gameTimer = new CountDownTimer(deadline - SystemClock.elapsedRealtime(), TIMER_TICK) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = (millisUntilFinished + TIMER_TICK - 1) / TIMER_TICK;
                timerTextView.setText(context.getString(R.string.timer_value, seconds));
            }

            @Override
            public void onFinish() {
                stopGame();
                timerTextView.setText(context.getString(R.string.timer_value, 0));
                onGameFinished.accept(currentScore);
            }
        };
        gameTimer.start();
    }

    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    void saveState(Bundle outState) {
        outState.putInt(STATE_SCORE, currentScore);
        outState.putLong(STATE_DEADLINE, deadline);
    }

    void restoreState(Bundle savedInstanceState) {
        currentScore = savedInstanceState.getInt(STATE_SCORE);
        deadline = savedInstanceState.getLong(STATE_DEADLINE);
    }

    private void startMoleLoop() {
        moleHandler.post(moleRunnable);
    }

    private void stopMoleLoop() {
        moleHandler.removeCallbacks(moleRunnable);
    }

    private void showMole(int index) {
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    private void hideMole() {
        if (currentMoleIndex != NO_MOLE) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = NO_MOLE;
        }
    }

    private void whackMole(Mole mole) {
        if (!isGameRunning || SystemClock.elapsedRealtime() >= deadline
                || mole.getIndex() != currentMoleIndex || !mole.isVisible()) {
            return;
        }
        currentScore++;
        hideMole();
        updateScoreText();
    }

    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_value, currentScore));
    }
}
