package nz.ac.waikato.compx202.whackamole;

import android.app.Application;

public class WhackAMoleApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        Leaderboard.getInstance().load(this);
    }
}
