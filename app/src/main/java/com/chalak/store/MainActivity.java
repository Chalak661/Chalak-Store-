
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

    int black = Color.rgb(13, 14, 18);
    int card = Color.rgb(29, 30, 37);
    int gold = Color.rgb(225, 180, 75);
    int white = Color.WHITE;
    LinearLayout main;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    void gap(int height) {
        View v = new View(this);
        main.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    void addMenu(String icon, String name, String description) {

        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.HORIZONTAL);
        item.setGravity(Gravity.CENTER_VERTICAL);
        item.setPadding(18, 15, 18, 15);
        item.setBackground(shape(card, 22));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 95);
        params.bottomMargin = 13;

        main.addView(item, params);

        TextView symbol = makeText(icon, 35, gold);
        symbol.setGravity(Gravity.CENTER);
        item.addView(symbol, new LinearLayout.LayoutParams(65, 65));

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setGravity(Gravity.CENTER_VERTICAL);
        info.setPadding(12, 0, 0, 0);

        item.addView(info, new LinearLayout.LayoutParams(
            0, -1, 1
        ));

        TextView title = makeText(name, 19, white);
        info.addView(title);

        TextView desc = makeText(description, 12,
            Color.LTGRAY);
        info.addView(desc);

        TextView arrow = makeText("‹", 32, gold);
        item.addView(arrow);

        item.setOnClickListener(v ->
            Toast.makeText(this, name,
                Toast.LENGTH_SHORT).show()
        );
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
        main.setPadding(20, 25, 20, 25);

        scroll.addView(main);
        setContentView(scroll);

        TextView logo = makeText("CHALAK STORE", 28, gold);
        logo.setGravity(Gravity.CENTER);
        main.addView(logo);

        TextView subtitle = makeText(
            "سیستەمی بەڕێوەبردنی کۆگا و فرۆشگا",
            15, white);
        subtitle.setGravity(Gravity.CENTER);
        main.addView(subtitle);

        gap(30);

        TextView welcome = makeText(
            "بەخێربێیت 👋", 24, white);
        main.addView(welcome);

        gap(20);

        TextView dashboard = makeText(
            "پوختەی کارەکان", 21, gold);
        main.addView(dashboard);

        gap(14);

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        main.addView(stats);

        addStat(stats, "📦", "کاڵاکان", "0");
        addStat(stats, "💰", "فرۆشتن", "0");

        gap(25);

        TextView menu = makeText(
            "بەشە سەرەکییەکان", 22, gold);
        main.addView(menu);

        gap(15);

        addMenu("📦", "کۆگا و کاڵاکان",
            "زیادکردن و بەڕێوەبردنی کاڵا");

        addMenu("🛒", "فرۆشتن",
            "تۆمارکردنی فرۆشتنی کاڵاکان");

        addMenu("📥", "کڕین",
            "تۆمارکردنی کڕینی کاڵا");

        addMenu("👥", "کڕیارەکان",
            "بەڕێوەبردنی زانیاری کڕیار");

        addMenu("🏢", "دابینکەرەکان",
            "بەڕێوەبردنی دابینکەر");

        addMenu("💵", "حسابات",
            "قەرز و پارەدان و وەرگرتن");

        addMenu("📊", "ڕاپۆرتەکان",
            "پوختەی فرۆشتن و قازانج");

        gap(20);

        TextView footer = makeText(
            "CHALAK STORE © 2026", 13, gold);
        footer.setGravity(Gravity.CENTER);
        main.addView(footer);
    }

    void addStat(LinearLayout parent,
                 String icon, String title, String value) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(15, 15, 15, 15);
        box.setBackground(shape(card, 20));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0, 110, 1);
        p.setMargins(5, 0, 5, 0);

        parent.addView(box, p);

        TextView a = makeText(icon + " " + title, 15, white);
        box.addView(a);

        TextView b = makeText(value, 26, gold);
        box.addView(b);
    }
}
