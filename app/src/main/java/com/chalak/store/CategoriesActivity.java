
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class CategoriesActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 30, 25, 25);
        layout.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("STORE CATEGORIES");
        title.setTextSize(27);
        title.setTextColor(Color.rgb(212, 175, 55));
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 10, 0, 30);
        layout.addView(title);

        String[] categories = {
            "Electronics",
            "Mobile Phones",
            "Computers",
            "Clothing",
            "Shoes",
            "Home & Kitchen",
            "Accessories",
            "Sports"
        };

        for (String category : categories) {
            TextView item = new TextView(this);
            item.setText("▸  " + category);
            item.setTextSize(18);
            item.setTextColor(Color.WHITE);
            item.setPadding(20, 18, 20, 18);
            item.setBackgroundColor(Color.rgb(35, 35, 35));

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                );
            params.setMargins(0, 5, 0, 5);
            layout.addView(item, params);
        }

        setContentView(layout);
    }
}
