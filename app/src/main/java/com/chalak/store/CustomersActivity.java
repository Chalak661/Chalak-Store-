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

public class CustomersActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;

    JSONArray customers;
    LinearLayout main;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(black);
        getWindow().setNavigationBarColor(black);

        loadCustomers();
        screen();
    }

    void loadCustomers() {
        try {
            customers = new JSONArray(
                getSharedPreferences("ChalakData",MODE_PRIVATE)
                .getString("customers","[]")
            );
        } catch(Exception e) {
            customers = new JSONArray();
        }
    }

    void saveCustomers() {
        getSharedPreferences("ChalakData",MODE_PRIVATE)
            .edit()
            .putString("customers",customers.toString())
            .apply();
    }

    void screen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(1);
        main.setPadding(22,25,22,25);
        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("👥 بەشی کڕیاران",27,gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
            "بەڕێوەبردنی زانیاری کڕیاران",16,white);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0,10,0,20);
        main.addView(subtitle);

        Button add = new Button(this);
        add.setText("➕ زیادکردنی کڕیاری نوێ");
        add.setTextColor(black);
        add.setBackground(shape(gold));

        main.addView(add,new LinearLayout.LayoutParams(-1,60));

        add.setOnClickListener(v -> addCustomer());

        showCustomers();
    }

    void addCustomer() {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(15,10,15,10);

        EditText name = field("ناوی کڕیار");
        EditText phone = field("ژمارەی مۆبایل");
        EditText address = field("ناونیشان");
        EditText notes = field("تێبینی");

        box.addView(name);
        box.addView(phone);
        box.addView(address);
        box.addView(notes);

        new AlertDialog.Builder(this)
            .setTitle("زیادکردنی کڕیار")
            .setView(box)
            .setPositiveButton("پاشەکەوت",(d,w)->{

                String n = name.getText().toString().trim();

                if(n.isEmpty()) {
                    message("تکایە ناوی کڕیار بنووسە");
                    return;
                }

                try {
                    JSONObject customer = new JSONObject();
                    customer.put("name",n);
                    customer.put("phone",phone.getText().toString());
                    customer.put("address",address.getText().toString());
                    customer.put("notes",notes.getText().toString());

                    customers.put(customer);
                    saveCustomers();
                    showCustomers();

                    message("کڕیار زیاد کرا");

                } catch(Exception e) {
                    message("هەڵەیەک ڕوویدا");
                }
            })
            .setNegativeButton("پاشگەزبوونەوە",null)
            .show();
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(black);
        e.setHintTextColor(Color.GRAY);
        e.setTextSize(16);
        e.setPadding(15,5,15,5);
        e.setBackground(shape(Color.rgb(235,235,235)));
        return e;
    }

    void showCustomers() {

        if(main == null) return;

        while(main.getChildCount()>2) {
            main.removeViewAt(2);
        }

        TextView heading = text(
            "لیستی کڕیاران: "+customers.length(),20,gold);
        heading.setPadding(0,25,0,15);
        main.addView(heading);

        for(int i=0;i<customers.length();i++) {

            final int index = i;
            JSONObject c = customers.optJSONObject(i);

            if(c == null) continue;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(1);
            card.setPadding(18,15,18,15);
            card.setBackground(shape(Color.rgb(35,35,42)));

            LinearLayout.LayoutParams cp =
                new LinearLayout.LayoutParams(-1,-2);
            cp.bottomMargin=15;
            main.addView(card,cp);

            TextView n = text(
                "👤 "+c.optString("name"),20,gold);
            card.addView(n);

            TextView p = text(
                "مۆبایل: "+c.optString("phone"),16,white);
            p.setPadding(0,8,0,0);
            card.addView(p);

            TextView a = text(
                "ناونیشان: "+c.optString("address"),15,white);
            a.setPadding(0,8,0,0);
            card.addView(a);

            TextView note = text(
                "تێبینی: "+c.optString("notes"),15,white);
            note.setPadding(0,8,0,10);
            card.addView(note);

            Button delete = new Button(this);
            delete.setText("سڕینەوەی کڕیار");
            delete.setTextColor(white);
            delete.setBackground(shape(Color.rgb(150,45,45)));
            card.addView(delete);

            delete.setOnClickListener(v -> {
                new AlertDialog.Builder(this)
                    .setTitle("سڕینەوە")
                    .setMessage("دڵنیایت لە سڕینەوەی ئەم کڕیارە؟")
                    .setPositiveButton("بەڵێ",(d,w)->{
                        customers.remove(index);
                        saveCustomers();
                        showCustomers();
                    })
                    .setNegativeButton("نەخێر",null)
                    .show();
            });
        }
    }

    void message(String value) {
        Toast.makeText(this,value,Toast.LENGTH_LONG).show();
    }
}
