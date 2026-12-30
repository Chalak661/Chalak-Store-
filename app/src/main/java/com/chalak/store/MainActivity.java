package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {

    int black = Color.rgb(13, 14, 18);
    int gold = Color.rgb(225, 180, 75);
    int white = Color.WHITE;
    int gray = Color.rgb(35, 37, 44);

    LinearLayout main;
    TextView stockCount, salesTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        home();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (main != null) updateSummary();
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    void home() {
        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(18, 22, 18, 20);
        main.setBackgroundColor(black);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(main);

        TextView title = text("CHALAK STORE", 25, gold);
        main.addView(title);

        TextView subtitle = text("سیستەمی بەڕێوەبردنی کۆگا و فرۆشتن", 15, white);
        subtitle.setPadding(0, 8, 0, 25);
        main.addView(subtitle);

        LinearLayout summary = new LinearLayout(this);
        summary.setOrientation(LinearLayout.HORIZONTAL);

        LinearLayout card1 = summaryCard("ژمارەی کاڵاکان");
        stockCount = (TextView) card1.getChildAt(1);

        LinearLayout card2 = summaryCard("کۆی فرۆشتن");
        salesTotal = (TextView) card2.getChildAt(1);

        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(0, 105, 1);
        cp.setMargins(5, 5, 5, 15);

        summary.addView(card1, cp);
        summary.addView(card2, cp);
        main.addView(summary);

        section("بەڕێوەبردنی کۆگا");

        addButton("📦  کۆگا و کاڵاکان", this::inventory);
        addButton("🛒  فرۆشتن", () ->
                startActivity(new Intent(this, SalesActivity.class)));
        addButton("📥  کڕینی کاڵا", () ->
                startActivity(new Intent(this, PurchaseActivity.class)));

        section("بەڕێوەبردنی کاروبار");

        addButton("👥  کڕیاران", () ->
                openCustomers());

        addButton("🚚  دابینکەران", () ->
                message("بەشی دابینکەران"));

        addButton("💰  حسابات و قەرز", () ->
                message("بەشی حسابات و قەرز"));

        addButton("📊  ڕاپۆرت", () ->
                message("بەشی ڕاپۆرت"));

        section("ڕێکخستن");

        addButton("⚙️  ڕێکخستن", () ->
                message("ڕێکخستن"));

        addButton("ℹ️  دەربارەی بەرنامە", () ->
                message("CHALAK STORE"));

        setContentView(scroll);
        updateSummary();
    }

    LinearLayout summaryCard(String label) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setBackground(shape(gray, 18));
        box.setPadding(5, 10, 5, 10);

        TextView name = text(label, 13, white);
        TextView value = text("0", 21, gold);

        box.addView(name);
        box.addView(value);

        return box;
    }

    void section(String name) {
        TextView t = text(name, 17, gold);
        t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        t.setPadding(5, 18, 5, 10);
        main.addView(t);
    }

    void addButton(String title, Runnable action) {
        TextView button = text(title, 16, white);
        button.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        button.setPadding(18, 0, 18, 0);
        button.setBackground(shape(gray, 15));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, 58);
        p.setMargins(0, 5, 0, 7);

        main.addView(button, p);
        button.setOnClickListener(v -> action.run());
    }

    void updateSummary() {
        if (stockCount == null || salesTotal == null) return;

        try {
            SharedPreferences sp =
                    getSharedPreferences("ChalakData", MODE_PRIVATE);

            JSONArray products =
                    new JSONArray(sp.getString("products", "[]"));

            int count = products.length();
            stockCount.setText(String.valueOf(count));

            SharedPreferences sales =
                    getSharedPreferences("ChalakSales", MODE_PRIVATE);

            JSONArray items =
                    new JSONArray(sales.getString("items", "[]"));

            double total = 0;

            for (int i = 0; i < items.length(); i++) {
                JSONObject obj = items.getJSONObject(i);
                total += obj.optDouble("total", 0);
            }

            salesTotal.setText(String.format("%.0f", total));

        } catch (Exception e) {
            stockCount.setText("0");
            salesTotal.setText("0");
        }
    }

    void inventory() {
        try {
            SharedPreferences sp =
                    getSharedPreferences("ChalakData", MODE_PRIVATE);

            JSONArray products =
                    new JSONArray(sp.getString("products", "[]"));

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(18, 20, 18, 20);
            layout.setBackgroundColor(black);

            TextView title = text("کۆگا و کاڵاکان", 22, gold);
            layout.addView(title);

            Button add = new Button(this);
            add.setText("زیادکردنی کاڵای نوێ");
            layout.addView(add);

            for (int i = 0; i < products.length(); i++) {
                JSONObject obj = products.getJSONObject(i);

                TextView item = text(
                        obj.optString("name") +
                        "\nکۆد: " + obj.optString("code") +
                        "\nنرخ: " + obj.optString("sell") +
                        " | ژمارە: " + obj.optString("qty"),
                        15, white
                );

                item.setBackground(shape(gray, 12));
                item.setPadding(10, 12, 10, 12);

                LinearLayout.LayoutParams p =
                        new LinearLayout.LayoutParams(-1, -2);
                p.setMargins(0, 8, 0, 8);

                layout.addView(item, p);
            }

            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setView(layout)
                    .setNegativeButton("داخستن", null)
                    .create();

            add.setOnClickListener(v -> {
                dialog.dismiss();
                addProduct();
            });

            dialog.show();

        } catch (Exception e) {
            message("هەڵەیەک ڕوویدا");
        }
    }

    void addProduct() {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(20, 10, 20, 10);

        EditText name = field("ناوی کاڵا");
        EditText code = field("کۆدی کاڵا");
        EditText buy = field("نرخی کڕین");
        EditText sell = field("نرخی فرۆشتن");
        EditText qty = field("ژمارە");

        form.addView(name);
        form.addView(code);
        form.addView(buy);
        form.addView(sell);
        form.addView(qty);

        new AlertDialog.Builder(this)
                .setTitle("زیادکردنی کاڵا")
                .setView(form)
                .setPositiveButton("پاشەکەوت", (d, w) -> {
                    try {
                        SharedPreferences sp =
                                getSharedPreferences("ChalakData", MODE_PRIVATE);

                        JSONArray products =
                                new JSONArray(sp.getString("products", "[]"));

                        JSONObject obj = new JSONObject();
                        obj.put("name", name.getText().toString());
                        obj.put("code", code.getText().toString());
                        obj.put("buy", Double.parseDouble(buy.getText().toString()));
                        obj.put("sell", Double.parseDouble(sell.getText().toString()));
                        obj.put("qty", Integer.parseInt(qty.getText().toString()));

                        products.put(obj);

                        sp.edit().putString("products", products.toString()).apply();

                        message("کاڵاکە پاشەکەوت کرا");
                        updateSummary();

                    } catch (Exception e) {
                        message("زانیارییەکان بە دروستی پڕ بکەرەوە");
                    }
                })
                .setNegativeButton("پاشگەزبوونەوە", null)
                .show();
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setSingleLine(true);
        e.setTextColor(black);
        e.setHintTextColor(Color.GRAY);
        return e;
    }

    void openCustomers() {
        try {
            startActivity(new Intent(this, CustomersActivity.class));
        } catch (Exception e) {
            message("بەشی کڕیاران هێشتا ئامادە نییە");
        }
    }

    void message(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
