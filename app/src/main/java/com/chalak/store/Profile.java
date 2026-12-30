
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;
import android.widget.ScrollView;
import android.content.SharedPreferences;
import android.widget.Toast;

public class Profile extends Activity {

    int gold = Color.rgb(220, 180, 70);
    EditText name, email, phone, address;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakProfile", MODE_PRIVATE);

        ScrollView scroll = new ScrollView(this);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 30);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("MY PROFILE");
        title.setTextSize(28);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        main.addView(title);

        name = addField(main, "Full Name", "name");
        email = addField(main, "Email Address", "email");
        phone = addField(main, "Phone Number", "phone");
        address = addField(main, "Home Address", "address");

        Button save = new Button(this);
        save.setText("SAVE PROFILE");
        save.setTextColor(Color.BLACK);
        save.setTextSize(16);
        save.setTypeface(null, Typeface.BOLD);
        save.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(gold)
        );

        LinearLayout.LayoutParams buttonParams =
            new LinearLayout.LayoutParams(-1, -2);
        buttonParams.setMargins(0, 25, 0, 10);
        main.addView(save, buttonParams);

        save.setOnClickListener(v -> saveProfile());

        scroll.addView(main);
        setContentView(scroll);
    }

    private EditText addField(
        LinearLayout main, String hint, String key) {

        TextView label = new TextView(this);
        label.setText(hint);
        label.setTextColor(gold);
        label.setTextSize(15);
        label.setPadding(5, 12, 5, 7);
        main.addView(label);

        EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setTextColor(Color.WHITE);
        field.setHintTextColor(Color.GRAY);
        field.setHint("Enter " + hint);
        field.setTextSize(16);
        field.setPadding(15, 12, 15, 12);
        field.setBackgroundColor(Color.rgb(35, 35, 35));
        field.setText(prefs.getString(key, ""));

        main.addView(field);

        return field;
    }

    private void saveProfile() {

        prefs.edit()
            .putString("name", name.getText().toString().trim())
            .putString("email", email.getText().toString().trim())
            .putString("phone", phone.getText().toString().trim())
            .putString("address", address.getText().toString().trim())
            .apply();

        Toast.makeText(
            this,
            "Profile Saved Successfully",
            Toast.LENGTH_SHORT
        ).show();
    }
}
