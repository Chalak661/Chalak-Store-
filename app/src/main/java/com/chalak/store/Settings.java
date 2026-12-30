
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class Settings extends Activity {

    int black = Color.rgb(13, 14, 18);
    int gold = Color.rgb(225, 180, 75);
    int white = Color.WHITE;
    int gray = Color.rgb(165, 165, 165);

    LinearLayout main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 25, 20, 20);
        main.setBackgroundColor(black);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(main);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("ڕێکخستنەکان");
        title.setTextColor(gold);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        addSpace(25);

        addSection("زانیاریی سیستەم");

        addInfo("ناوی بەرنامە", "CHALAK STORE");
        addInfo("وەشانی بەرنامە", "1.0");
        addInfo("زمان", "کوردی");
        addInfo("دراو", "دیناری عێراقی IQD");

        addSpace(20);

        addSection("تایبەتمەندییەکان");

        addInfo("بەشی فرۆشتن", "بەڕێوەبردنی فرۆشتن");
        addInfo("بەشی کڕین", "بەڕێوەبردنی کڕین");
        addInfo("کڕیاران", "تۆمار و بەڕێوەبردنی کڕیار");
        addInfo("دابینکەران", "تۆمار و بەڕێوەبردنی دابینکەر");
        addInfo("حسابات", "قەرز و پارەدان");
        addInfo("ڕاپۆرت", "پوختەی کار و خەرجی");

        addSpace(25);

        Button back = new Button(this);
        back.setText("گەڕانەوە بۆ سەرەتا");
        back.setTextColor(black);
        back.setTextSize(16);
        back.setTypeface(null, Typeface.BOLD);
        back.setBackground(bg(gold, 14));

        main.addView(back, new LinearLayout.LayoutParams(
                -1, 55));

        back.setOnClickListener(v -> finish());

        TextView footer = new TextView(this);
        footer.setText("CHALAK STORE\nBusiness Management System");
        footer.setTextColor(gray);
        footer.setTextSize(12);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 30, 0, 10);
        main.addView(footer);
    }

    void addSection(String text) {
        TextView section = new TextView(this);
        section.setText(text);
        section.setTextColor(gold);
        section.setTextSize(19);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(5, 10, 5, 12);
        main.addView(section);
    }

    void addInfo(String name, String value) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 13, 16, 13);
        card.setBackground(bg(Color.rgb(29, 30, 36), 12));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 9);
        main.addView(card, params);

        TextView title = new TextView(this);
        title.setText(name);
        title.setTextColor(gray);
        title.setTextSize(13);
        card.addView(title);

        TextView detail = new TextView(this);
        detail.setText(value);
        detail.setTextColor(white);
        detail.setTextSize(17);
        detail.setTypeface(null, Typeface.BOLD);
        detail.setPadding(0, 5, 0, 0);
        card.addView(detail);
    }

    void addSpace(int height) {
        View space = new View(this);
        main.addView(space, new LinearLayout.LayoutParams(1, height));
    }

    GradientDrawable bg(int color, int radius) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(radius);
        return shape;
    }
}
