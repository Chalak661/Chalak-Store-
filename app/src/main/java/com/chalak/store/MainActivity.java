package com.chalak.store;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {

    private final int black = Color.rgb(13, 14, 18);
    private final int panel = Color.rgb(25, 27, 33);
    private final int gold = Color.rgb(225, 180, 75);
    private final int white = Color.WHITE;
    private final int gray = Color.rgb(165, 165, 170);

    private LinearLayout main;
    private TextView salesValue, productsValue, customersValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildDashboard();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (main != null) refreshDashboard();
    }

    private void buildDashboard() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 25, 20, 30);

        scroll.addView(main);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("CHALAK STORE");
        title.setTextColor(gold);
        title.setTextSize(27);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("سیستەمی بەڕێوەبردنی کۆگا و فرۆشتن");
        subtitle.setTextColor(gray);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        main.addView(subtitle);

        addSectionTitle("پوختەی کاروبار");

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.VERTICAL);

        salesValue = addStat(stats, "کۆی فرۆشتن", "0 IQD");
        productsValue = addStat(stats, "ژمارەی بەرهەمەکان", "0");
        customersValue = addStat(stats, "ژمارەی کڕیارەکان", "0");

        main.addView(stats);

        addSectionTitle("بەشەکانی سیستەم");

        addMenu("🛒", "فرۆشتن", "تۆمارکردنی فرۆشتنی کاڵا",
                SalesActivity.class);

        addMenu("📦", "کڕین", "زیادکردنی کاڵا بۆ کۆگا",
                PurchaseActivity.class);

        addMenu("👥", "کڕیارەکان", "زیادکردن و بەڕێوەبردنی کڕیار",
                CustomersActivity.class);

        addMenu("⭐", "دڵخوازەکان", "بەشی کاڵا دڵخوازەکان",
                Favorites.class);

        addMenu("🏢", "دابینکەرەکان", "بەڕێوەبردنی دابینکەر",
                SuppliersActivity.class);

        addMenu("💰", "قەرز و پارەدان", "بەڕێوەبردنی قەرز و پارەدان",
                AccountsActivity.class);

        addMenu("📊", "ڕاپۆرتەکان", "بینینی ڕاپۆرتی کاروبار",
                ReportsActivity.class);

        addMenu("💸", "خەرجییەکان", "تۆمارکردنی خەرجییەکان",
                ExpensesActivity.class);

        addMenu("⚙️", "ڕێکخستن", "ڕێکخستنی سیستەم",
                SettingsActivity.class);

        TextView footer = new TextView(this);
        footer.setText("CHALAK STORE  •  IQD");
        footer.setTextColor(gold);
        footer.setGravity(Gravity.CENTER);
        footer.setTextSize(12);
        footer.setPadding(0, 25, 0, 10);
        main.addView(footer);

        refreshDashboard();
    }

    private TextView addStat(
            LinearLayout parent,
            String label,
            String value) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 15, 18, 15);
        card.setBackground(background(panel, 16, gold));

        LinearLayout.LayoutParams cp =
                new LinearLayout.LayoutParams(
                        -1, -2);
        cp.setMargins(0, 5, 0, 8);
        parent.addView(card, cp);

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextColor(gray);
        name.setTextSize(14);
        card.addView(name);

        TextView number = new TextView(this);
        number.setText(value);
        number.setTextColor(gold);
        number.setTextSize(22);
        number.setTypeface(null, Typeface.BOLD);
        number.setPadding(0, 5, 0, 0);
        card.addView(number);

        return number;
    }

    private void addSectionTitle(String text) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextColor(gold);
        title.setTextSize(18);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(3, 22, 3, 12);
        main.addView(title);
    }

    private void addMenu(
            String icon,
            String title,
            String description,
            Class<?> target) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(16, 16, 16, 16);
        card.setBackground(background(panel, 15, 0));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 5, 0, 7);
        main.addView(card, params);

        TextView symbol = new TextView(this);
        symbol.setText(icon);
        symbol.setTextSize(27);
        symbol.setGravity(Gravity.CENTER);
        card.addView(symbol, new LinearLayout.LayoutParams(55, 55));

        LinearLayout texts = new LinearLayout(this);
        texts.setOrientation(LinearLayout.VERTICAL);
        texts.setPadding(12, 0, 0, 0);

        card.addView(texts, new LinearLayout.LayoutParams(
                0, -2, 1));

        TextView name = new TextView(this);
        name.setText(title);
        name.setTextColor(white);
        name.setTextSize(16);
        name.setTypeface(null, Typeface.BOLD);
        texts.addView(name);

        TextView desc = new TextView(this);
        desc.setText(description);
        desc.setTextColor(gray);
        desc.setTextSize(12);
        desc.setPadding(0, 4, 0, 0);
        texts.addView(desc);

        TextView arrow = new TextView(this);
        arrow.setText("‹");
        arrow.setTextColor(gold);
        arrow.setTextSize(30);
        card.addView(arrow);

        card.setOnClickListener(v -> {
            try {
                startActivity(new Intent(MainActivity.this, target));
            } catch (Exception e) {
                Toast.makeText(
                        MainActivity.this,
                        "نەتوانرا بەشەکە بکرێتەوە",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void refreshDashboard() {
        JSONArray products = StoreData.getProducts(this);
        JSONArray customers = StoreData.getCustomers(this);
        JSONArray sales = StoreData.getSales(this);

        double totalSales = 0;

        for (int i = 0; i < sales.length(); i++) {
            JSONObject item = sales.optJSONObject(i);
            if (item != null) {
                totalSales += item.optDouble("total", 0);
            }
        }

        salesValue.setText(StoreData.currency(totalSales));
        productsValue.setText(String.valueOf(products.length()));
        customersValue.setText(String.valueOf(customers.length()));
    }

    private GradientDrawable background(
            int color, int radius, int stroke) {

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);

        if (stroke != 0) {
            bg.setStroke(1, stroke);
        }

        return bg;
    }
}
