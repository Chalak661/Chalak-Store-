package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Help extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 30, 25, 20);
        layout.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("❓ Help & Support");
        title.setTextSize(26);
        title.setTextColor(Color.rgb(220, 180, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 30);

        layout.addView(title);

        addItem(layout, "How to Order", "چۆن داواکاری بکەیت لە Chalak Store.");
        addItem(layout, "Payment Help", "یارمەتی لە بەشی پارەدان.");
        addItem(layout, "Delivery Help", "زانیاری دەربارەی گەیاندنی کاڵاکان.");
        addItem(layout, "Contact Support", "بۆ کێشە و پرسیارەکان پەیوەندی بکە بە پشتگیری.");

        setContentView(layout);
    }

    private void addItem(LinearLayout layout, String heading, String message) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackgroundColor(Color.rgb(30, 30, 30));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 18);

        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextSize(18);
        title.setTextColor(Color.rgb(220, 180, 70));

        TextView description = new TextView(this);
        description.setText(message);
        description.setTextSize(15);
        description.setTextColor(Color.WHITE);
        description.setPadding(0, 8, 0, 0);

        card.addView(title);
        card.addView(description);

        layout.addView(card, params);
    }
}
