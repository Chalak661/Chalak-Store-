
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

public class Orders extends Activity {

    int gold = Color.rgb(220, 180, 70);
    LinearLayout main;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakOrders", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 30);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("MY ORDERS");
        title.setTextSize(28);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        main.addView(title);

        loadOrders();

        scroll.addView(main);
        setContentView(scroll);
    }

    private void loadOrders() {

        try {
            JSONArray orders = new JSONArray(
                prefs.getString("items", "[]")
            );

            if (orders.length() == 0) {
                TextView empty = new TextView(this);
                empty.setText("No Orders Yet");
                empty.setTextSize(20);
                empty.setTextColor(Color.WHITE);
                empty.setGravity(Gravity.CENTER);
                empty.setPadding(0, 60, 0, 25);
                main.addView(empty);

                TextView info = new TextView(this);
                info.setText("Your orders will appear here.");
                info.setTextColor(Color.LTGRAY);
                info.setGravity(Gravity.CENTER);
                main.addView(info);
                return;
            }

            for (int i = orders.length() - 1; i >= 0; i--) {

                JSONObject order = orders.getJSONObject(i);

                String orderName = order.optString(
                    "name", "Order"
                );

                String orderPrice = order.optString(
                    "total", "0"
                );

                String status = order.optString(
                    "status", "Pending"
                );

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(20, 18, 20, 18);
                card.setBackgroundColor(Color.rgb(35, 35, 35));

                TextView name = new TextView(this);
                name.setText("ORDER: " + orderName);
                name.setTextColor(Color.WHITE);
                name.setTextSize(18);
                name.setTypeface(null, Typeface.BOLD);

                TextView price = new TextView(this);
                price.setText("TOTAL: $" + orderPrice);
                price.setTextColor(gold);
                price.setTextSize(17);
                price.setPadding(0, 12, 0, 8);

                TextView state = new TextView(this);
                state.setText("STATUS: " + status);
                state.setTextColor(Color.LTGRAY);
                state.setTextSize(15);

                card.addView(name);
                card.addView(price);
                card.addView(state);

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
                params.setMargins(0, 8, 0, 8);

                main.addView(card, params);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
