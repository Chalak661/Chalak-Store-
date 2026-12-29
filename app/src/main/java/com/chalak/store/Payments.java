
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Payments extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(25, 30, 25, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("Payments");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(220, 180, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);

        main.addView(title);

        String[] methods = {
            "Cash on Delivery",
            "Credit / Debit Card",
            "Bank Transfer"
        };

        for (String method : methods) {
            TextView item = new TextView(this);
            item.setText(method);
            item.setTextSize(19);
            item.setTextColor(Color.WHITE);
            item.setGravity(Gravity.CENTER);
            item.setPadding(20, 25, 20, 25);
            item.setBackgroundColor(Color.rgb(35, 35, 35));

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
            params.setMargins(0, 8, 0, 8);

            main.addView(item, params);
        }

        setContentView(main);
    }
}
