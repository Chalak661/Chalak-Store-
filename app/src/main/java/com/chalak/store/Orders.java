
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Orders extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(25, 30, 25, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("My Orders");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(220, 180, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);

        main.addView(title);

        TextView empty = new TextView(this);
        empty.setText("No Orders Yet");
        empty.setTextSize(20);
        empty.setTextColor(Color.WHITE);
        empty.setGravity(Gravity.CENTER);
        empty.setPadding(0, 60, 0, 30);

        main.addView(empty);

        TextView status = new TextView(this);
        status.setText("Your orders will appear here.");
        status.setTextSize(15);
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);

        main.addView(status);

        setContentView(main);
    }
}
