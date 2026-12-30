
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputType;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ExpensesActivity extends Activity {

    int black = Color.rgb(13, 14, 18);
    int gold = Color.rgb(225, 180, 75);
    int white = Color.WHITE;
    int gray = Color.rgb(165, 165, 165);

    LinearLayout main, list;
    TextView totalText;

    JSONArray expenses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        expenses = StoreData.getExpenses(this);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(18, 20, 18, 20);
        main.setBackgroundColor(black);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(main);

        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("خەرجییەکانی دوکان");
        title.setTextColor(gold);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        totalText = new TextView(this);
        totalText.setTextColor(white);
        totalText.setTextSize(19);
        totalText.setGravity(Gravity.CENTER);
        totalText.setPadding(10, 22, 10, 22);
        main.addView(totalText);

        Button addButton = new Button(this);
        addButton.setText("＋ زیادکردنی خەرجی");
        addButton.setTextColor(black);
        addButton.setTextSize(16);
        addButton.setBackground(background(gold, 14));
        main.addView(addButton);

        addButton.setOnClickListener(v -> showAddDialog());

        TextView historyTitle = new TextView(this);
        historyTitle.setText("مێژووی خەرجییەکان");
        historyTitle.setTextColor(gold);
        historyTitle.setTextSize(19);
        historyTitle.setTypeface(null, Typeface.BOLD);
        historyTitle.setPadding(0, 25, 0, 12);
        main.addView(historyTitle);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        main.addView(list);

        refreshList();
    }

    GradientDrawable background(int color, int radius) {
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(color);
        bg.setCornerRadius(radius);
        return bg;
    }

    EditText createInput(String hint, int type) {
        EditText input = new EditText(this);
        input.setHint(hint);
        input.setTextColor(white);
        input.setHintTextColor(gray);
        input.setTextSize(16);
        input.setSingleLine(true);
        input.setInputType(type);
        input.setPadding(18, 12, 18, 12);
        input.setBackground(background(Color.rgb(35, 36, 42), 12));
        return input;
    }

    void showAddDialog() {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(20, 10, 20, 10);
        box.setBackgroundColor(black);

        EditText category = createInput("جۆری خەرجی (وەک کارەبا)", InputType.TYPE_CLASS_TEXT);
        EditText amount = createInput("بڕی پارە بە دینار", InputType.TYPE_CLASS_NUMBER);
        EditText note = createInput("تێبینی (ئارەزوومەندانە)", InputType.TYPE_CLASS_TEXT);

        box.addView(category);
        addSpace(box, 10);
        box.addView(amount);
        addSpace(box, 10);
        box.addView(note);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("تۆمارکردنی خەرجی")
                .setView(box)
                .setNegativeButton("پاشگەزبوونەوە", null)
                .setPositiveButton("تۆمارکردن", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(gold);
            dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(gray);

            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {

                String c = category.getText().toString().trim();
                String a = amount.getText().toString().trim();
                String n = note.getText().toString().trim();

                if (c.isEmpty() || a.isEmpty()) {
                    Toast.makeText(this, "جۆری خەرجی و بڕی پارە پڕ بکەرەوە", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double value = Double.parseDouble(a);

                    if (value <= 0) {
                        Toast.makeText(this, "بڕی پارە دەبێت لە سفر زیاتر بێت", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    JSONObject item = new JSONObject();
                    item.put("category", c);
                    item.put("amount", value);
                    item.put("note", n);
                    item.put("date", new SimpleDateFormat("yyyy/MM/dd - HH:mm", Locale.getDefault()).format(new Date()));

                    expenses.put(item);
                    StoreData.saveExpenses(this, expenses);

                    refreshList();
                    dialog.dismiss();

                    Toast.makeText(this, "خەرجییەکە تۆمارکرا", Toast.LENGTH_SHORT).show();

                } catch (Exception e) {
                    Toast.makeText(this, "هەڵەیەک ڕوویدا", Toast.LENGTH_SHORT).show();
                }
            });
        });

        dialog.show();
    }

    void addSpace(LinearLayout box, int height) {
        View space = new View(this);
        box.addView(space, new LinearLayout.LayoutParams(1, height));
    }

    void refreshList() {

        list.removeAllViews();

        double total = 0;

        for (int i = 0; i < expenses.length(); i++) {
            JSONObject item = expenses.optJSONObject(i);
            if (item != null) {
                total += item.optDouble("amount", 0);
            }
        }

        totalText.setText("کۆی گشتی خەرجی: " +
                StoreData.currency(total));

        if (expenses.length() == 0) {
            TextView empty = new TextView(this);
            empty.setText("هێشتا هیچ خەرجییەک تۆمار نەکراوە");
            empty.setTextColor(gray);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(10, 30, 10, 30);
            list.addView(empty);
            return;
        }

        for (int i = expenses.length() - 1; i >= 0; i--) {

            final int index = i;
            JSONObject item = expenses.optJSONObject(i);
            if (item == null) continue;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(16, 14, 16, 14);
            card.setBackground(background(Color.rgb(29, 30, 36), 14));

            LinearLayout.LayoutParams cardParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT);
            cardParams.setMargins(0, 0, 0, 12);
            list.addView(card, cardParams);

            TextView name = new TextView(this);
            name.setText("جۆر: " + item.optString("category", "خەرجی"));
            name.setTextColor(gold);
            name.setTextSize(18);
            name.setTypeface(null, Typeface.BOLD);
            card.addView(name);

            TextView price = new TextView(this);
            price.setText("بڕ: " + StoreData.currency(item.optDouble("amount", 0)));
            price.setTextColor(white);
            price.setTextSize(16);
            price.setPadding(0, 7, 0, 0);
            card.addView(price);

            TextView date = new TextView(this);
            date.setText("بەروار: " + item.optString("date", ""));
            date.setTextColor(gray);
            date.setTextSize(13);
            date.setPadding(0, 5, 0, 0);
            card.addView(date);

            String noteText = item.optString("note", "");
            if (!noteText.isEmpty()) {
                TextView note = new TextView(this);
                note.setText("تێبینی: " + noteText);
                note.setTextColor(gray);
                note.setTextSize(14);
                note.setPadding(0, 5, 0, 0);
                card.addView(note);
            }

            Button delete = new Button(this);
            delete.setText("سڕینەوە");
            delete.setTextColor(white);
            delete.setBackground(background(Color.rgb(150, 45, 45), 10));
            card.addView(delete);

            delete.setOnClickListener(v -> {
                new AlertDialog.Builder(this)
                        .setTitle("سڕینەوەی خەرجی")
                        .setMessage("دڵنیایت لە سڕینەوەی ئەم خەرجییە؟")
                        .setNegativeButton("نەخێر", null)
                        .setPositiveButton("بەڵێ، بیسڕەوە", (d, w) -> {
                            expenses.remove(index);
                            StoreData.saveExpenses(this, expenses);
                            refreshList();
                            Toast.makeText(this, "سڕایەوە", Toast.LENGTH_SHORT).show();
                        })
                        .show();
            });
        }
    }
}
