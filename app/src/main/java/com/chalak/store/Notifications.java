
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;
import android.widget.Toast;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

public class Notifications extends Activity {

    LinearLayout layout;
    int gold = Color.rgb(220, 180, 70);
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(
            "ChalakNotifications", MODE_PRIVATE
        );

        ScrollView scroll = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(22, 30, 22, 25);
        layout.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("MY NOTIFICATIONS");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 30);
        layout.addView(title);

        loadNotifications();

        scroll.addView(layout);
        setContentView(scroll);
    }

    private void loadNotifications() {

        try {
            JSONArray items = new JSONArray(
                prefs.getString("items", "[]")
            );

            if (items.length() == 0) {
                addNotification(
                    "Welcome to Chalak Store",
                    "سوپاس بۆ بەکارهێنانی Chalak Store"
                );

                addNotification(
                    "Special Offers",
                    "داشکاندنی تایبەت بە زوو ڕادەگەیەنرێت"
                );

                addNotification(
                    "Order Updates",
                    "زانیاری نوێ لەسەر داواکارییەکانت"
                );

                return;
            }

            for (int i = items.length() - 1; i >= 0; i--) {
                JSONObject item = items.getJSONObject(i);

                addNotification(
                    item.optString("title"),
                    item.optString("message")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addNotification(
        String titleText, String message) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackgroundColor(Color.rgb(35, 35, 35));

        TextView title = new TextView(this);
        title.setText("🔔 " + titleText);
        title.setTextSize(18);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(gold);

        TextView description = new TextView(this);
        description.setText(message);
        description.setTextSize(15);
        description.setTextColor(Color.WHITE);
        description.setPadding(0, 10, 0, 12);

        TextView remove = new TextView(this);
        remove.setText("REMOVE");
        remove.setTextSize(14);
        remove.setTextColor(gold);
        remove.setGravity(Gravity.RIGHT);

        remove.setOnClickListener(v -> {
            removeNotification(titleText, message);
        });

        card.addView(title);
        card.addView(description);
        card.addView(remove);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, 0, 0, 15);
        layout.addView(card, params);
    }

    private void removeNotification(
        String title, String message) {

        try {
            JSONArray oldItems = new JSONArray(
                prefs.getString("items", "[]")
            );

            JSONArray newItems = new JSONArray();

            for (int i = 0; i < oldItems.length(); i++) {
                JSONObject item = oldItems.getJSONObject(i);

                if (!item.optString("title").equals(title)
                    || !item.optString("message").equals(message)) {
                    newItems.put(item);
                }
            }

            prefs.edit()
                .putString("items", newItems.toString())
                .apply();

            Toast.makeText(
                this,
                "Notification removed",
                Toast.LENGTH_SHORT
            ).show();

            recreate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
