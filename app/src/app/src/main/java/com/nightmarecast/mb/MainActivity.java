
package com.nightmarecast.mb;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(12, 12, 20));

        TextView title = new TextView(this);
        title.setText("NIGHTMARECAST MB");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Dreamcast Emulator");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.LTGRAY);

        layout.addView(title);
        layout.addView(subtitle);

        setContentView(layout);
    }
}
