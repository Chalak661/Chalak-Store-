
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.Toast;
import android.view.View;

public class ProductsActivity extends Activity {

    LinearLayout main;
    int gold = Color.rgb(220, 180, 70);
    int black = Color.rgb(15, 15, 15);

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

        ScrollView scroll = new ScrollView(this);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 25, 22, 25);
        main.setBackgroundColor(black);

        TextView title = new TextView(this);
        title.setText("CHALAK PRODUCTS");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 10);
        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Discover Our Latest Products");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(15);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 0, 0, 25);
        main.addView(subtitle);

        for (int i = 0; i < names.length; i++) {
            addProduct(names[i], prices[i]);
        }

        scroll.addView(main);
        setContentView(scroll);
    }

    private void addProduct(String name, String price) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(20, 18, 20, 18);
        card.setBackgroundColor(Color.rgb(35, 35, 35));

        TextView productName = new TextView(this);
        productName.setText(name);
        productName.setTextSize(20);
        productName.setTextColor(Color.WHITE);
        productName.setTypeface(null, Typeface.BOLD);

        TextView productPrice = new TextView(this);
        productPrice.setText("Price: " + price);
        productPrice.setTextSize(17);
        productPrice.setTextColor(gold);
        productPrice.setPadding(0, 10, 0, 12);

        TextView addButton = new TextView(this);
        addButton.setText("+ ADD TO CART");
        addButton.setTextSize(15);
        addButton.setTextColor(black);
        addButton.setTypeface(null, Typeface.BOLD);
        addButton.setGravity(Gravity.CENTER);
        addButton.setPadding(15, 14, 15, 14);
        addButton.setBackgroundColor(gold);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(
                    ProductsActivity.this,
                    name + " selected",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });

        card.addView(productName);
        card.addView(productPrice);
        card.addView(addButton);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 8, 0, 8);

        main.addView(card, params);
    }
}
