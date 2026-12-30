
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

public class Favorites extends Activity {

    LinearLayout main;
    int gold = Color.rgb(220, 180, 70);
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakFavorites", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("MY FAVORITES ♥");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        main.addView(title);

        loadFavorites();

        scroll.addView(main);
        setContentView(scroll);
    }

    private void loadFavorites() {
        try {
            JSONArray favorites = new JSONArray(
                prefs.getString("items", "[]")
            );

            if (favorites.length() == 0) {
                TextView empty = new TextView(this);
                empty.setText("No Favorites Yet ♥");
                empty.setTextSize(20);
                empty.setTextColor(Color.WHITE);
                empty.setGravity(Gravity.CENTER);
                empty.setPadding(0, 60, 0, 30);
                main.addView(empty);
                return;
            }

            for (int i = 0; i < favorites.length(); i++) {
                final String name = favorites.getString(i);

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(20, 18, 20, 18);
                card.setBackgroundColor(Color.rgb(35, 35, 35));

                TextView product = new TextView(this);
                product.setText("♥  " + name);
                product.setTextSize(19);
                product.setTextColor(Color.WHITE);

                TextView remove = new TextView(this);
                remove.setText("REMOVE");
                remove.setTextSize(14);
                remove.setTextColor(gold);
                remove.setPadding(0, 15, 0, 5);

                remove.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        removeFavorite(name);
                    }
                });

                card.addView(product);
                card.addView(remove);

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(-1, -2);
                params.setMargins(0, 8, 0, 8);

                main.addView(card, params);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void removeFavorite(String name) {
        try {
            JSONArray oldItems = new JSONArray(
                prefs.getString("items", "[]")
            );

            JSONArray newItems = new JSONArray();

            for (int i = 0; i < oldItems.length(); i++) {
                String item = oldItems.getString(i);

                if (!item.equals(name)) {
                    newItems.put(item);
                }
            }

            prefs.edit()
                .putString("items", newItems.toString())
                .apply();

            Toast.makeText(
                this,
                "Removed from favorites",
                Toast.LENGTH_SHORT
            ).show();

            recreate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
