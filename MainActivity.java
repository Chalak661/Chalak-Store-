package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.view.Gravity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView title = new TextView(this);
        title.setText("Chalak Store");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(190, 150, 50));
        title.setGravity(Gravity.CENTER);

        title.setBackgroundColor(Color.WHITE);

        setContentView(title);
    }
}
