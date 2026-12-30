
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Switch;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import android.content.SharedPreferences;
import android.view.ViewGroup;

public class Settings extends Activity {

    int gold = Color.rgb(220, 180, 70);
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakSettings", MODE_PRIVATE);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 30);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("APP SETTINGS");
        title.setTextSize(28);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        main.addView(title);

        addLabel(main, "Language");

        String[] languages = {
            "English",
            "کوردی",
            "العربية"
        };

        Spinner language = new Spinner(this);

        ArrayAdapter<String> adapter =
            new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                languages
            );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        language.setAdapter(adapter);

        String savedLanguage =
            prefs.getString("language", "English");

        for (int i = 0; i < languages.length; i++) {
            if (languages[i].equals(savedLanguage)) {
                language.setSelection(i);
                break;
            }
        }

        main.addView(language);

        addLabel(main, "Notifications");

        Switch notifications = new Switch(this);
        notifications.setText("Enable Notifications");
        notifications.setTextColor(Color.WHITE);
        notifications.setTextSize(17);
        notifications.setButtonTintList(
            android.content.res.ColorStateList.valueOf(gold)
        );

        notifications.setChecked(
            prefs.getBoolean("notifications", true)
        );

        main.addView(notifications);

        addLabel(main, "Privacy");

        TextView privacy = new TextView(this);
        privacy.setText(
            "Your profile information is stored locally on this device."
        );
        privacy.setTextSize(15);
        privacy.setTextColor(Color.LTGRAY);
        privacy.setPadding(15, 15, 15, 15);
        privacy.setBackgroundColor(Color.rgb(35, 35, 35));
        main.addView(privacy);

        TextView save = new TextView(this);
        save.setText("SAVE SETTINGS");
        save.setTextSize(16);
        save.setTextColor(Color.BLACK);
        save.setTypeface(null, Typeface.BOLD);
        save.setGravity(Gravity.CENTER);
        save.setPadding(15, 17, 15, 17);
        save.setBackgroundColor(gold);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 30, 0, 20);
        main.addView(save, params);

        save.setOnClickListener(v -> {

            prefs.edit()
                .putString(
                    "language",
                    language.getSelectedItem().toString()
                )
                .putBoolean(
                    "notifications",
                    notifications.isChecked()
                )
                .apply();

            Toast.makeText(
                this,
                "Settings Saved",
                Toast.LENGTH_SHORT
            ).show();
        });

        setContentView(main);
    }

    private void addLabel(
        LinearLayout main, String text) {

        TextView label = new TextView(this);
        label.setText(text);
        label.setTextColor(gold);
        label.setTextSize(18);
        label.setTypeface(null, Typeface.BOLD);
        label.setPadding(5, 22, 5, 10);

        main.addView(label);
    }
}
