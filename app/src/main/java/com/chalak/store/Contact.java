package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Contact extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("CONTACT US");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(212, 175, 55));
        title.setGravity(Gravity.CENTER);

        TextView info = new TextView(this);
        info.setText(
            "CHALAK STORE\n\n" +
            "Contact Us\n\n" +
            "Email: contact@chalakstore.com\n\n" +
            "We are here to help you."
        );
        info.setTextSize(18);
        info.setTextColor(Color.WHITE);
        info.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(info);

        setContentView(layout);
    }
}
