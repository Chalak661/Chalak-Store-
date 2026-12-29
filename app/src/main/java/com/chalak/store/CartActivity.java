
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class CartActivity extends Activity {

    LinearLayout main;
    int gold = Color.rgb(220, 180, 70);
    SharedPreferences prefs;
    double total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakCart", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);
        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 30);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("MY SHOPPING CART");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 30);
        main.addView(title);

        loadCart();

        scroll.addView(main);
        setContentView(scroll);
    }

    private void loadCart() {
        try {
            JSONArray cart = new JSONArray(
                prefs.getString("items", "[]")
            );

            total = 0;

            if (cart.length() == 0) {
                TextView empty = new TextView(this);
                empty.setText("Your cart is empty");
                empty.setTextColor(Color.WHITE);
                empty.setTextSize(19);
                empty.setGravity(Gravity.CENTER);
                empty.setPadding(0, 60, 0, 40);
                main.addView(empty);
            }

            for (int i = 0; i < cart.length(); i++) {
                JSONObject item = cart.getJSONObject(i);
                String name = item.getString("name");
                double price = item.getDouble("price");
                int quantity = item.getInt("quantity");

                total += price * quantity;

                TextView product = new TextView(this);
                product.setText(
                    name + "\nPrice: $" + price +
                    "\nQuantity: " + quantity
                );
                product.setTextColor(Color.WHITE);
                product.setTextSize(18);
                product.setPadding(20, 20, 20, 20);
                product.setBackgroundColor(Color.rgb(35, 35, 35));

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
                params.setMargins(0, 8, 0, 8);
                main.addView(product, params);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        TextView totalView = new TextView(this);
        totalView.setText(String.format(
            java.util.Locale.US, "TOTAL: $%.2f", total
        ));
        totalView.setTextColor(gold);
        totalView.setTextSize(24);
        totalView.setTypeface(null, Typeface.BOLD);
        totalView.setGravity(Gravity.CENTER);
        totalView.setPadding(0, 30, 0, 20);
        main.addView(totalView);
    }
}
