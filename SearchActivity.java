
package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.EditText;
import android.text.TextWatcher;
import android.text.Editable;

public class SearchActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(25, 30, 25, 25);
        main.setBackgroundColor(Color.rgb(15, 15, 15));

        TextView title = new TextView(this);
        title.setText("Search");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(220, 180, 70));
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 25);

        main.addView(title);

        EditText search = new EditText(this);
        search.setHint("Search products...");
        search.setTextColor(Color.WHITE);
        search.setHintTextColor(Color.GRAY);
        search.setSingleLine(true);

        main.addView(search);

        TextView result = new TextView(this);
        result.setTextColor(Color.WHITE);
        result.setTextSize(18);
        result.setPadding(10, 30, 10, 10);

        main.addView(result);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(
                CharSequence s, int start, int before, int count) {
                if (s.length() == 0) {
                    result.setText("");
                } else {
                    result.setText("Searching for: " + s);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        setContentView(main);
    }
}
