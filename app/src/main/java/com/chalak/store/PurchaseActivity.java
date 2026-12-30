
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PurchaseActivity extends Activity {

    int black = Color.rgb(13, 14, 18);
    int gold = Color.rgb(225, 180, 75);
    int white = Color.WHITE;

    JSONArray products;
    JSONArray purchases;

    Spinner spinner;
    EditText quantity, price;
    TextView total, stockInfo;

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

    EditText field(String hint, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.LTGRAY);
        e.setTextSize(17);
        e.setInputType(type);
        e.setPadding(18, 10, 18, 10);
        e.setBackground(shape(Color.rgb(35, 35, 42)));
        return e;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        loadData();
        screen();
    }

    void loadData() {
        products = StoreData.getProducts(this);
        purchases = StoreData.getPurchases(this);
    }

    void screen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22, 25, 22, 25);

        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("📥 بەشی کڕین", 27, gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
                "زیادکردنی کاڵا بۆ کۆگا", 16, white);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 10, 0, 20);
        main.addView(subtitle);

        if (products.length() == 0) {
            TextView empty = text(
                    "هیچ کاڵایەک لە کۆگا نییە", 19, white);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, 60, 0, 30);
            main.addView(empty);
            return;
        }

        TextView label = text("هەڵبژاردنی کاڵا", 19, gold);
        label.setPadding(0, 20, 0, 12);
        main.addView(label);

        spinner = new Spinner(this);

        String[] names = new String[products.length()];

        for (int i = 0; i < products.length(); i++) {
            JSONObject product = products.optJSONObject(i);
            names[i] = product == null
                    ? "Unknown Product"
                    : product.optString("name");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                names);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);
        main.addView(spinner);

        stockInfo = text("", 16, white);
        stockInfo.setPadding(5, 12, 5, 12);
        main.addView(stockInfo);

        spinner.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {
                        updateStock();
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent) {
                    }
                });

        addLabel(main, "ژمارەی کڕین");

        quantity = field(
                "ژمارە بنووسە",
                InputType.TYPE_CLASS_NUMBER);
        main.addView(quantity);

        addLabel(main, "نرخی کڕین بۆ یەک دانە");

        price = field(
                "نرخی کڕین",
                InputType.TYPE_CLASS_NUMBER |
                InputType.TYPE_NUMBER_FLAG_DECIMAL);
        main.addView(price);

        Button calculate = new Button(this);
        calculate.setText("هەژمارکردنی کۆی کڕین");
        calculate.setTextColor(black);
        calculate.setBackground(shape(gold));

        LinearLayout.LayoutParams bp =
                new LinearLayout.LayoutParams(-1, 60);
        bp.topMargin = 25;
        main.addView(calculate, bp);

        total = text("کۆی کڕین: 0 IQD", 23, gold);
        total.setGravity(Gravity.CENTER);
        total.setPadding(0, 25, 0, 25);
        main.addView(total);

        Button save = new Button(this);
        save.setText("پاشەکەوتکردنی کڕین");
        save.setTextColor(black);
        save.setBackground(shape(gold));

        main.addView(save,
                new LinearLayout.LayoutParams(-1, 60));

        calculate.setOnClickListener(v -> calculateTotal());
        save.setOnClickListener(v -> savePurchase());
    }

    void addLabel(LinearLayout main, String value) {
        TextView label = text(value, 19, gold);
        label.setPadding(0, 22, 0, 10);
        main.addView(label);
    }

    void updateStock() {
        try {
            JSONObject item = products.getJSONObject(
                    spinner.getSelectedItemPosition());

            stockInfo.setText(
                    "بڕی ئێستای کۆگا: " +
                    item.optInt("qty", 0));

        } catch (Exception e) {
            stockInfo.setText("");
        }
    }

    double getTotal() {
        int q = Integer.parseInt(
                quantity.getText().toString().trim());

        double p = Double.parseDouble(
                price.getText().toString().trim());

        if (q <= 0 || p <= 0) {
            throw new IllegalArgumentException();
        }

        return q * p;
    }

    void calculateTotal() {
        try {
            total.setText(
                    "کۆی کڕین: " +
                    StoreData.currency(getTotal()));

        } catch (Exception e) {
            message("ژمارە و نرخ بە دروستی بنووسە");
        }
    }

    void savePurchase() {

        try {
            int q = Integer.parseInt(
                    quantity.getText().toString().trim());

            double p = Double.parseDouble(
                    price.getText().toString().trim());

            if (q <= 0 || p <= 0) {
                message("زانیارییەکان هەڵەن");
                return;
            }

            int position = spinner.getSelectedItemPosition();

            JSONObject item = products.getJSONObject(position);

            String productName = item.optString("name");
            int oldQty = item.optInt("qty", 0);
            double purchaseTotal = q * p;

            // نوێکردنەوەی کۆگا
            item.put("qty", oldQty + q);
            item.put("buy", p);

            StoreData.saveProducts(this, products);

            // تۆمارکردنی مێژووی کڕین
            JSONObject record = new JSONObject();

            record.put("name", productName);
            record.put("quantity", q);
            record.put("unitPrice", p);
            record.put("total", purchaseTotal);

            record.put("date",
                    new SimpleDateFormat(
                            "yyyy/MM/dd - HH:mm",
                            Locale.getDefault()
                    ).format(new Date()));

            purchases.put(record);

            StoreData.savePurchases(this, purchases);

            new AlertDialog.Builder(this)
                    .setTitle("کڕین پاشەکەوت کرا")
                    .setMessage(
                            "کاڵا: " + productName +
                            "\nژمارە: " + q +
                            "\nنرخی یەک دانە: " + StoreData.currency(p) +
                            "\nکۆی کڕین: " + StoreData.currency(purchaseTotal) +
                            "\nکۆی نوێی کۆگا: " + (oldQty + q)
                    )
                    .setPositiveButton("باشە", (d, w) -> finish())
                    .show();

        } catch (Exception e) {
            message("تکایە زانیارییەکان پڕ بکەرەوە و دووبارە هەوڵ بدەرەوە");
        }
    }

    void message(String value) {
        Toast.makeText(
                this,
                value,
                Toast.LENGTH_LONG
        ).show();
    }
}
