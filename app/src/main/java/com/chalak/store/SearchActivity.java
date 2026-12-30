
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.ScrollView;
import android.text.TextWatcher;
import android.text.Editable;

public class SearchActivity extends Activity {

    LinearLayout results;
    int gold = Color.rgb(220, 180, 70);

    String[] names = {
        "Smart Phone",
        "Laptop Computer",
        "Wireless Headphones",
        "Smart Watch",
        "Bluetooth Speaker",
        "Digital Camera",
        "Gaming Console",
        "Tablet"
    };

    String[] prices = {
        "$250", "$650", "$45", "$80",
        "$55", "$320", "$400", "$210"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("CHALAK SEARCH");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 25);
        main.addView(title);

        EditText search = new EditText(this);
        search.setHint("Search products...");
        search.setTextColor(Color.WHITE);
        search.setHintTextColor(Color.GRAY);
        search.setSingleLine(true);
        search.setTextSize(17);
        search.setPadding(18, 12, 18, 12);
        search.setBackgroundColor(Color.rgb(40, 40, 40));
        main.addView(search);

        ScrollView scroll = new ScrollView(this);

        results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);
        results.setPadding(0, 20, 0, 15);

        scroll.addView(results);
        main.addView(scroll);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(
                CharSequence s, int start, int before, int count) {
                searchProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        setContentView(main);
    }

    private void searchProducts(String query) {

        results.removeAllViews();

        if (query.trim().isEmpty()) {
            return;
        }

        int found = 0;

        for (int i = 0; i < names.length; i++) {

            if (names[i].toLowerCase().contains(
                query.trim().toLowerCase())) {

                found++;

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(18, 18, 18, 18);
                card.setBackgroundColor(Color.rgb(35, 35, 35));

                TextView name = new TextView(this);
                name.setText(names[i]);
                name.setTextColor(Color.WHITE);
                name.setTextSize(19);
                name.setTypeface(null, Typeface.BOLD);

                TextView price = new TextView(this);
                price.setText("Price: " + prices[i]);
                price.setTextColor(gold);
                price.setTextSize(16);
                price.setPadding(0, 10, 0, 0);

                card.addView(name);
                card.addView(price);

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
                params.setMargins(0, 7, 0, 7);

                results.addView(card, params);
            }
        }

        if (found == 0) {
            TextView empty = new TextView(this);
            empty.setText("No products found");
            empty.setTextColor(Color.LTGRAY);
            empty.setTextSize(18);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, 35, 0, 20);
            results.addView(empty);
        }
    }
}
