
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Button;
import android.widget.Toast;
import android.content.SharedPreferences;

public class Payments extends Activity {

    int gold = Color.rgb(220, 180, 70);
    RadioGroup methods;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakPayments", MODE_PRIVATE);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 30, 22, 30);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("PAYMENT METHODS");
        title.setTextSize(27);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);
        main.addView(title);

        TextView info = new TextView(this);
        info.setText("Choose your preferred payment method");
        info.setTextSize(16);
        info.setTextColor(Color.LTGRAY);
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 0, 0, 20);
        main.addView(info);

        methods = new RadioGroup(this);
        methods.setOrientation(RadioGroup.VERTICAL);

        String[] options = {
            "Cash on Delivery",
            "Credit / Debit Card",
            "Bank Transfer"
        };

        String saved = prefs.getString(
            "method", "Cash on Delivery"
        );

        for (String option : options) {

            RadioButton radio = new RadioButton(this);
            radio.setText(option);
            radio.setTextSize(18);
            radio.setTextColor(Color.WHITE);
            radio.setPadding(12, 18, 12, 18);
            radio.setButtonTintList(
                android.content.res.ColorStateList.valueOf(gold)
            );

            methods.addView(radio);

            if (option.equals(saved)) {
                radio.setChecked(true);
            }
        }

        main.addView(methods);

        Button save = new Button(this);
        save.setText("SAVE PAYMENT METHOD");
        save.setTextColor(Color.BLACK);
        save.setTextSize(15);
        save.setTypeface(null, Typeface.BOLD);
        save.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(gold)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 30, 0, 15);
        main.addView(save, params);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selectedId = methods.getCheckedRadioButtonId();

                if (selectedId == -1) {
                    Toast.makeText(
                        Payments.this,
                        "Please choose a payment method",
                        Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                RadioButton selected = findViewById(selectedId);

                prefs.edit()
                    .putString(
                        "method",
                        selected.getText().toString()
                    )
                    .apply();

                Toast.makeText(
                    Payments.this,
                    "Payment method saved",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });

        setContentView(main);
    }
}
