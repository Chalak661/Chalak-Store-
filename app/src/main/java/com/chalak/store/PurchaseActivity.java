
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

public class PurchaseActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;

    JSONArray products;
    Spinner spinner;
    EditText quantity, price;
    TextView total;

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(20);
        return d;
    }

    TextView text(String value,int size,int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }

    EditText field(String hint,int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.LTGRAY);
        e.setTextSize(17);
        e.setInputType(type);
        e.setPadding(18,10,18,10);
        e.setBackground(shape(Color.rgb(35,35,42)));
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
        try {
            products = new JSONArray(
                getSharedPreferences("ChalakData",MODE_PRIVATE)
                .getString("products","[]")
            );
        } catch(Exception e) {
            products = new JSONArray();
        }
    }

    void screen() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(1);
        main.setPadding(22,25,22,25);
        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("📥 بەشی کڕین",27,gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
            "زیادکردنی کاڵا بۆ کۆگا",16,white);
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
            new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,names);

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);
        main.addView(spinner);

        TextView qLabel = text("ژمارەی کڕین",19,gold);
        qLabel.setPadding(0,25,0,10);
        main.addView(qLabel);

        quantity = field("ژمارە بنووسە",2);
        main.addView(quantity);

        TextView pLabel = text("نرخی کڕین بۆ یەک دانە",19,gold);
        pLabel.setPadding(0,20,0,10);
        main.addView(pLabel);

        price = field("نرخی کڕین",8194);
        main.addView(price);

        Button calculate = new Button(this);
        calculate.setText("هەژمارکردنی کۆی کڕین");
        calculate.setTextColor(black);
        calculate.setBackground(shape(gold));

        LinearLayout.LayoutParams bp =
            new LinearLayout.LayoutParams(-1,60);
        bp.topMargin=25;
        main.addView(calculate,bp);

        total = text("کۆی کڕین: 0",23,gold);
        total.setGravity(Gravity.CENTER);
        total.setPadding(0,25,0,25);
        main.addView(total);

        Button save = new Button(this);
        save.setText("پاشەکەوتکردنی کڕین");
        save.setTextColor(black);
        save.setBackground(shape(gold));
        main.addView(save,new LinearLayout.LayoutParams(-1,60));

        calculate.setOnClickListener(v->calculateTotal());
        save.setOnClickListener(v->savePurchase());
    }

    double getTotal() {
        int q = Integer.parseInt(
            quantity.getText().toString().trim());

        double p = Double.parseDouble(
            price.getText().toString().trim());

        if(q<=0 || p<0) throw new IllegalArgumentException();

        return q*p;
    }

    void calculateTotal() {
        try {
            total.setText("کۆی کڕین: "+getTotal());
        } catch(Exception e) {
            message("ژمارە و نرخ بە دروستی بنووسە");
        }
    }

    void savePurchase() {

        if(products.length()==0) {
            message("هیچ کاڵایەک لە کۆگا نییە");
            return;
        }

        try {
            int q = Integer.parseInt(
                quantity.getText().toString().trim());

            double p = Double.parseDouble(
                price.getText().toString().trim());

            if(q<=0 || p<0) {
                message("زانیارییەکان هەڵەن");
                return;
            }

            JSONObject item = products.getJSONObject(
                spinner.getSelectedItemPosition());

            item.put("qty",item.optInt("qty")+q);
            item.put("buy",p);

            getSharedPreferences("ChalakData",MODE_PRIVATE)
                .edit()
                .putString("products",products.toString())
                .apply();

            new AlertDialog.Builder(this)
                .setTitle("کڕین پاشەکەوت کرا")
                .setMessage(
                    "کاڵا: "+item.optString("name")+
                    "\nژمارە: "+q+
                    "\nکۆی نرخ: "+(q*p)+
                    "\nژمارەی نوێی کۆگا: "+item.optInt("qty")
                )
                .setPositiveButton("باشە",(d,w)->finish())
                .show();

        } catch(Exception e) {
            message("تکایە زانیارییەکان پڕ بکەرەوە");
        }
    }

    void message(String value) {
        Toast.makeText(this,value,Toast.LENGTH_LONG).show();
    }
}
