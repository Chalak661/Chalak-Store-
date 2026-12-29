
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class CartActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(25, 30, 25, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("Shopping Cart");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(220, 180, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);

        main.addView(title);

        TextView empty = new TextView(this);
        empty.setText("Your cart is empty");
        empty.setTextSize(20);
        empty.setTextColor(Color.WHITE);
        empty.setGravity(Gravity.CENTER);
        empty.setPadding(0, 60, 0, 30);

        main.addView(empty);

        TextView total = new TextView(this);
        total.setText("Total: $0.00");
        total.setTextSize(22);
        total.setTextColor(Color.rgb(220, 180, 70));
        total.setGravity(Gravity.CENTER);

        main.addView(total);

        setContentView(main);
    }
}
