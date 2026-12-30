
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SalesActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;

    LinearLayout main;
    JSONArray products;

    Spinner spinner;
    TextView totalText, stockText, priceText;
    EditText quantityInput;

    JSONObject selectedProduct;

    double total = 0;
    double unitPrice = 0;
    double unitCost = 0;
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
        products = StoreData.getProducts(this);
        if (products == null) {
            products = new JSONArray();
        }
    }

    void createScreen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(22,25,22,30);

        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("🛒 بەشی فرۆشتن",27,gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
            "تۆمارکردن و بەڕێوەبردنی فرۆشتن",16,white);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0,10,0,20);
        main.addView(subtitle);

        addLabel("هەڵبژاردنی کاڵا");

        spinner = new Spinner(this);

        String[] names = new String[products.length()];

        for(int i=0; i<products.length(); i++) {
            JSONObject p = products.optJSONObject(i);
            names[i] = p == null ? "کاڵا" :
                p.optString("name","کاڵا");
        }

        if(names.length == 0) {
            names = new String[]{"هیچ کاڵایەک نییە"};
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

        stockText = text("بڕی بەردەست: 0",17,white);
        stockText.setPadding(0,18,0,5);
        main.addView(stockText);

        priceText = text("نرخی تاکە: 0",17,gold);
        priceText.setPadding(0,5,0,15);
        main.addView(priceText);

        addLabel("ژمارەی کاڵا");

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

        Button calculate = button("هەژمارکردنی کۆی پارە");

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1,60);
        bp.topMargin = 25;
        main.addView(calculate,bp);

        totalText = text("کۆی پارە: 0",23,gold);
        totalText.setGravity(Gravity.CENTER);
        totalText.setPadding(0,25,0,25);
        main.addView(totalText);

        Button confirm = button("پشتڕاستکردنەوەی فرۆشتن");

        LinearLayout.LayoutParams cp =
            new LinearLayout.LayoutParams(-1,60);
        main.addView(confirm,cp);

        spinner.setOnItemSelectedListener(
            new AdapterView.OnItemSelectedListener() {

                public void onNothingSelected(AdapterView<?> p) {}

                public void onItemSelected(
                    AdapterView<?> p, View v,
                    int position, long id) {

                    selectedProduct = null;
                    total = 0;
                    quantity = 0;

                    quantityInput.setText("");
                    totalText.setText("کۆی پارە: 0");

                    updateProductInfo(position);
                }
            }
        );

        calculate.setOnClickListener(v -> calculateTotal());
        confirm.setOnClickListener(v -> confirmSale());
    }

    void addLabel(String value) {
        TextView label = text(value,19,gold);
        label.setPadding(0,22,0,10);
        main.addView(label);
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(black);
        b.setTextSize(16);
        b.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        b.setBackground(shape(gold));
        return b;
    }

    void updateProductInfo(int position) {

        if(products.length() == 0) {
            stockText.setText("بڕی بەردەست: 0");
            priceText.setText("نرخی تاکە: 0");
            return;
        }

        try {
            JSONObject p = products.getJSONObject(position);

            stockText.setText(
                "بڕی بەردەست: " + p.optInt("qty")
            );

            priceText.setText(
                "نرخی تاکە: " + p.optDouble("sell")
            );

        } catch(Exception e) {
            message("هەڵە لە خوێندنەوەی زانیاری کاڵا");
        }
    }

    void calculateTotal() {

        if(products.length() == 0) {
            message("هیچ کاڵایەک لە کۆگا نییە");
            return;
        }

        try {
            quantity = Integer.parseInt(
                quantityInput.getText().toString().trim()
            );

            if(quantity <= 0) {
                message("ژمارەی دروست بنووسە");
                return;
            }

            selectedProduct = products.getJSONObject(
                spinner.getSelectedItemPosition()
            );

            int available = selectedProduct.optInt("qty");
            unitPrice = selectedProduct.optDouble("sell");

            if(unitPrice <= 0) {
                message("نرخی فرۆشتنی کاڵا دیاری نەکراوە");
                return;
            }

            if(quantity > available) {
                message("ژمارەی کاڵا لە کۆگا بەس نییە");
                return;
            }

            total = unitPrice * quantity;

            totalText.setText(
                "کۆی پارە: " + String.format(
                    Locale.US,"%.2f",total
                )
            );

        } catch(Exception e) {
            selectedProduct = null;
            total = 0;
            message("تکایە زانیارییەکان بە دروستی پڕ بکەرەوە");
        }
    }

    void confirmSale() {

        if(selectedProduct == null || total <= 0) {
            message("سەرەتا کۆی پارە هەژمار بکە");
            return;
        }

        try {
            int available = selectedProduct.optInt("qty");

            if(quantity <= 0 || quantity > available) {
                message("کاڵای بەردەست بەس نییە");
                return;
            }

            // تێچووی تاکە و کۆی تێچوو
            unitCost = selectedProduct.optDouble("buy", 0);
            double totalCost = unitCost * quantity;

            int newStock = available - quantity;

            // پاشەکەوتکردنی بڕی نوێی کۆگا
            selectedProduct.put("qty",newStock);

            boolean productSaved =
                StoreData.saveProducts(this, products);

            if(!productSaved) {
                selectedProduct.put("qty",available);
                message("هەڵە لە پاشەکەوتکردنی کۆگا");
                return;
            }

            // تۆمارکردنی فرۆشتن
            JSONArray sales = StoreData.getSales(this);

            if(sales == null) {
                sales = new JSONArray();
            }

            JSONObject sale = new JSONObject();

            sale.put("name",
                selectedProduct.optString("name"));

            sale.put("quantity",quantity);
            sale.put("unitPrice",unitPrice);
            sale.put("total",total);

            // زانیاری تێچوو بۆ ڕاپۆرتی قازانج
            sale.put("unitCost",unitCost);
            sale.put("cost",totalCost);

            sale.put("date",
                new SimpleDateFormat(
                    "yyyy-MM-dd HH:mm",
                    Locale.getDefault()
                ).format(new Date())
            );

            sales.put(sale);

            boolean salesSaved =
                StoreData.saveSales(this, sales);

            if(!salesSaved) {
                // گەڕاندنەوەی بڕی کۆگا ئەگەر فرۆشتن پاشەکەوت نەبوو
                selectedProduct.put("qty",available);
                StoreData.saveProducts(this, products);

                message("فرۆشتن تۆمار نەکرا؛ کۆگا گەڕێندرایەوە");
                return;
            }

            new AlertDialog.Builder(this)
                .setTitle("فرۆشتن تەواو بوو")
                .setMessage(
                    "کاڵا: " + selectedProduct.optString("name") +
                    "\nژمارە: " + quantity +
                    "\nنرخی تاکە: " + unitPrice +
                    "\nکۆی فرۆشتن: " + total +
                    "\nکۆی تێچوو: " + totalCost +
                    "\nبڕی ماوە لە کۆگا: " + newStock
                )
                .setPositiveButton("باشە",(d,w)->{
                    finish();
                })
                .show();

        } catch(Exception e) {
            message("هەڵەیەک ڕوویدا لە تۆمارکردنی فرۆشتن");
        }
    }

    void message(String value) {
        Toast.makeText(this,value,
            Toast.LENGTH_LONG).show();
    }
}
