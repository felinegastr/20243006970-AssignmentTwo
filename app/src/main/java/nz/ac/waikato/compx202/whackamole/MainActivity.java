package nz.ac.waikato.compx202.whackamole;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.btn_play).setOnClickListener(view -> onClickPlay());
    }

    public void onClickPlay() {
        startActivity(new Intent(this, GameActivity.class));
    }
}
