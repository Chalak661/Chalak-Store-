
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
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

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

    double[] prices = {
        250, 650, 45, 80, 55, 320, 400, 210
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

    private void addProduct(String name, double price) {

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
        productPrice.setText("Price: $" + price);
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
                addToCart(name, price);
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

    private void addToCart(String name, double price) {

        try {
            SharedPreferences prefs =
                getSharedPreferences("ChalakCart", MODE_PRIVATE);

            JSONArray cart = new JSONArray(
                prefs.getString("items", "[]")
            );

            boolean found = false;

            for (int i = 0; i < cart.length(); i++) {
                JSONObject item = cart.getJSONObject(i);

                if (item.getString("name").equals(name)) {
                    int quantity = item.getInt("quantity");
                    item.put("quantity", quantity + 1);
                    found = true;
                    break;
                }
            }

            if (!found) {
                JSONObject newItem = new JSONObject();
                newItem.put("name", name);
                newItem.put("price", price);
                newItem.put("quantity", 1);
                cart.put(newItem);
            }

            prefs.edit()
                .putString("items", cart.toString())
                .apply();

            Toast.makeText(
                this,
                name + " added to cart!",
                Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {
            Toast.makeText(
                this,
                "Could not add product",
                Toast.LENGTH_SHORT
            ).show();
        }
    }
}
