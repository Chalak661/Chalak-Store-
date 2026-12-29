
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class SalesActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;

    LinearLayout main;
    JSONArray products;
    Spinner spinner;
    TextView totalText;
    EditText quantityInput;

    JSONObject selectedProduct;
    double total = 0;
    int quantity = 0;

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(20);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        loadProducts();
        createScreen();
    }

    void loadProducts() {
        try {
            String data = getSharedPreferences(
                "ChalakData", MODE_PRIVATE
            ).getString("products", "[]");

            products = new JSONArray(data);

        } catch(Exception e) {
            products = new JSONArray();
        }
    }

    void createScreen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22,25,22,25);

        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("🛒 بەشی فرۆشتن",27,gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
            "تۆمارکردنی فرۆشتنی کاڵاکان",16,white);
        subtitle.setGravity(Gravity.CENTER);
        main.addView(subtitle);

        TextView label = text("هەڵبژاردنی کاڵا",19,gold);
        label.setPadding(0,35,0,12);
        main.addView(label);

        spinner = new Spinner(this);

        String[] names = new String[products.length()];

        for(int i=0;i<products.length();i++) {
            names[i] = products.optJSONObject(i)
                .optString("name");
        }

        ArrayAdapter<String> adapter =
            new ArrayAdapter<String>(
                this,
                android.R.layout.simple_spinner_item,
                names
            );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        spinner.setAdapter(adapter);

        main.addView(spinner);

        TextView quantityLabel = text(
            "ژمارەی کاڵا",19,gold);
        quantityLabel.setPadding(0,25,0,10);
        main.addView(quantityLabel);

        quantityInput = new EditText(this);
        quantityInput.setHint("ژمارە بنووسە");
        quantityInput.setTextColor(white);
        quantityInput.setHintTextColor(Color.GRAY);
        quantityInput.setTextSize(18);
        quantityInput.setInputType(2);
        quantityInput.setPadding(18,12,18,12);
        quantityInput.setBackground(shape(
            Color.rgb(35,35,42)));

        main.addView(quantityInput);

        Button calculate = new Button(this);
        calculate.setText("هەژمارکردنی کۆی پارە");
        calculate.setTextColor(black);
        calculate.setTextSize(17);
        calculate.setBackground(shape(gold));

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1,60);
        bp.topMargin=25;
        main.addView(calculate,bp);

        totalText = text("کۆی پارە: 0",23,gold);
        totalText.setGravity(Gravity.CENTER);
        totalText.setPadding(0,25,0,25);
        main.addView(totalText);

        Button confirm = new Button(this);
        confirm.setText("پشتڕاستکردنەوەی فرۆشتن");
        confirm.setTextColor(black);
        confirm.setTextSize(17);
        confirm.setBackground(shape(gold));

        main.addView(confirm,new LinearLayout.LayoutParams(-1,60));

        calculate.setOnClickListener(v -> calculateTotal());

        confirm.setOnClickListener(v -> confirmSale());

        spinner.setOnItemSelectedListener(
            new AdapterView.OnItemSelectedListener() {
                public void onNothingSelected(
                    AdapterView<?> p) {}

                public void onItemSelected(
                    AdapterView<?> p, android.view.View v,
                    int position, long id) {
                    total = 0;
                    totalText.setText("کۆی پارە: 0");
                }
            }
        );
    }

    void calculateTotal() {

        if(products.length()==0) {
            message("هیچ کاڵایەک لە کۆگا نییە");
            return;
        }

        try {
            quantity = Integer.parseInt(
                quantityInput.getText().toString()
            );

            if(quantity <= 0) {
                message("ژمارەی دروست بنووسە");
                return;
            }

            selectedProduct = products.getJSONObject(
                spinner.getSelectedItemPosition()
            );

            int available = selectedProduct.optInt("qty");

            if(quantity > available) {
                message("ژمارەی کاڵا لە کۆگا بەس نییە");
                return;
            }

            double price = selectedProduct.optDouble("sell");

            total = price * quantity;

            totalText.setText(
                "کۆی پارە: " + total
            );

        } catch(Exception e) {
            message("تکایە زانیارییەکان پڕ بکەرەوە");
        }
    }

    void confirmSale() {

        if(selectedProduct == null || total <= 0) {
            message("سەرەتا کۆی پارە هەژمار بکە");
            return;
        }

        int available = selectedProduct.optInt("qty");

        if(quantity > available) {
            message("کاڵای بەردەست بەس نییە");
            return;
        }

        try {
            selectedProduct.put("qty",
                available - quantity);

            String data = products.toString();

            getSharedPreferences(
                "ChalakData", MODE_PRIVATE
            ).edit().putString("products",data).apply();

            new AlertDialog.Builder(this)
                .setTitle("فرۆشتن تەواو بوو")
                .setMessage(
                    "کاڵا: " + selectedProduct.optString("name") +
                    "\nژمارە: " + quantity +
                    "\nکۆی پارە: " + total
                )
                .setPositiveButton("باشە",(d,w)->{
                    finish();
                })
                .show();

        } catch(Exception e) {
            message("هەڵەیەک ڕوویدا");
        }
    }

    void message(String value) {
        Toast.makeText(this,value,
            Toast.LENGTH_LONG).show();
    }
}
