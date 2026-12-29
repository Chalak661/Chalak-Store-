
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.content.Intent;

public class MainActivity extends Activity {

    LinearLayout layout;
    int gold = Color.rgb(212, 175, 55);
    int black = Color.rgb(15, 15, 15);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(22, 35, 22, 30);
        layout.setBackgroundColor(black);

        TextView title = new TextView(this);
        title.setText("CHALAK STORE");
        title.setTextSize(30);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Premium Shopping Experience");
        subtitle.setTextSize(14);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        layout.addView(subtitle);

        addSection("MAIN MENU");

        addButton("🛍  Products", ProductsActivity.class);
        addButton("▦  Categories", CategoriesActivity.class);
        addButton("⌕  Search", SearchActivity.class);
        addButton("🛒  Shopping Cart", CartActivity.class);
        addButton("♥  Favorites", Favorites.class);

        addSection("MY ACCOUNT");

        addButton("👤  My Profile", Profile.class);
        addButton("📦  My Orders", Orders.class);
        addButton("💳  Payments", Payments.class);
        addButton("🔔  Notifications", Notifications.class);

        addSection("MORE");

        addButton("⚙  Settings", Settings.class);
        addButton("❓  Help", Help.class);
        addButton("☎  Contact Us", Contact.class);
        addButton("ⓘ  About Us", About.class);

        TextView footer = new TextView(this);
        footer.setText("CHALAK STORE © 2026");
        footer.setTextColor(gold);
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 25, 0, 10);
        layout.addView(footer);

        scroll.addView(layout);
        setContentView(scroll);
    }

    private void addSection(String name) {
        TextView section = new TextView(this);
        section.setText(name);
        section.setTextColor(gold);
        section.setTextSize(16);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(5, 20, 5, 10);
        layout.addView(section);
    }

    private void addButton(String name, Class<?> page) {
        TextView button = new TextView(this);
        button.setText(name);
        button.setTextColor(Color.WHITE);
        button.setTextSize(17);
        button.setGravity(Gravity.CENTER_VERTICAL);
        button.setPadding(20, 17, 15, 17);
        button.setBackgroundColor(Color.rgb(35, 35, 35));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 5, 0, 5);
        layout.addView(button, params);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, page);
                startActivity(intent);
            }
        });
    }
}
