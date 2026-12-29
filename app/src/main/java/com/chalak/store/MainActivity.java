
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    int black = Color.rgb(13, 13, 16);
    int gold = Color.rgb(230, 180, 65);
    int white = Color.WHITE;

    LinearLayout main;

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    void space(int height) {
        View v = new View(this);
        main.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 25, 22, 25);

        scroll.addView(main);
        setContentView(scroll);

        TextView logo = text("CHALAK STORE", 29, gold);
        logo.setGravity(Gravity.CENTER);
        main.addView(logo);

        TextView subtitle = text("Your Digital World", 15, white);
        subtitle.setGravity(Gravity.CENTER);
        main.addView(subtitle);

        space(30);

        TextView welcome = text("بەخێربێیت بۆ چالاک ستۆر", 23, white);
        main.addView(welcome);

        space(20);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("گەڕان بەدوای ئەپ...");
        search.setTextColor(white);
        search.setHintTextColor(Color.LTGRAY);
        search.setTextSize(17);
        search.setPadding(20, 12, 20, 12);
        search.setBackground(bg(Color.rgb(35,35,40), 25));

        main.addView(search, new LinearLayout.LayoutParams(
            -1, 58
        ));

        space(28);

        TextView title = text("✦  ئەپەکان", 24, gold);
        main.addView(title);

        space(15);

        addApp("📱", "ئەپی نوێ", "بەم زووانە زیاد دەکرێت");
        addApp("🚗", "Kurd Auto AI", "یارمەتی و زانیاری ئۆتۆمبێل");
        addApp("🎮", "یارییەکان", "یارییە نوێکان");

        space(30);

        TextView footer = text("CHALAK STORE © 2026", 14, gold);
        footer.setGravity(Gravity.CENTER);
        main.addView(footer);
    }

    void addApp(String icon, String name, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(17, 18, 17, 18);
        card.setBackground(bg(Color.rgb(29,29,34), 22));

        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1, -2);
        cp.bottomMargin = 15;
        main.addView(card, cp);

        TextView appIcon = text(icon, 38, gold);
        appIcon.setGravity(Gravity.CENTER);
        card.addView(appIcon, new LinearLayout.LayoutParams(65, 65));

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setPadding(12, 0, 0, 0);

        card.addView(info, new LinearLayout.LayoutParams(
            0, -2, 1
        ));

        TextView appName = text(name, 20, white);
        info.addView(appName);

        TextView desc = text(description, 13, Color.LTGRAY);
        info.addView(desc);

        TextView button = text("زیاتر", 16, black);
        button.setGravity(Gravity.CENTER);
        button.setBackground(bg(gold, 18));

        card.addView(button, new LinearLayout.LayoutParams(
            75, 45
        ));
    }
}
