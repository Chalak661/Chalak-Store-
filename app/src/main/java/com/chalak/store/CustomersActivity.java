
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

public class CustomersActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;
    int gray = Color.rgb(35,37,44);

    JSONArray customers;
    LinearLayout main;
    EditText search;

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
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
        main.setPadding(20,25,20,25);
        scroll.addView(main);
        setContentView(scroll);

        TextView title = text("👥 بەشی کڕیاران",26,gold);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        TextView subtitle = text(
            "بەڕێوەبردنی زانیاری کڕیاران",15,white);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0,10,0,20);
        main.addView(subtitle);

        Button add = new Button(this);
        add.setText("➕ زیادکردنی کڕیاری نوێ");
        add.setTextColor(black);
        add.setBackground(shape(gold));
        main.addView(add,new LinearLayout.LayoutParams(-1,58));
        add.setOnClickListener(v -> addCustomer());

        search = new EditText(this);
        search.setHint("گەڕان بە ناو یان مۆبایل...");
        search.setSingleLine(true);
        search.setTextColor(white);
        search.setHintTextColor(Color.LTGRAY);
        search.setPadding(15,5,15,5);
        search.setBackground(shape(gray));

        LinearLayout.LayoutParams sp =
            new LinearLayout.LayoutParams(-1,55);
        sp.setMargins(0,15,0,10);
        main.addView(search,sp);

        search.addTextChangedListener(new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s,int a,int c,int f) {}
            public void onTextChanged(CharSequence s,int start,int before,int count) {
                showCustomers();
            }
            public void afterTextChanged(android.text.Editable e) {}
        });

        showCustomers();
    }

    void addCustomer() {
        customerForm(null,-1);
    }

    void editCustomer(int index) {
        customerForm(customers.optJSONObject(index),index);
    }

    void customerForm(JSONObject old,int index) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(15,10,15,10);

        EditText name = field("ناوی کڕیار");
        EditText phone = field("ژمارەی مۆبایل");
        EditText address = field("ناونیشان");
        EditText notes = field("تێبینی");

        if(old != null) {
            name.setText(old.optString("name"));
            phone.setText(old.optString("phone"));
            address.setText(old.optString("address"));
            notes.setText(old.optString("notes"));
        }

        box.addView(name);
        box.addView(phone);
        box.addView(address);
        box.addView(notes);

        new AlertDialog.Builder(this)
            .setTitle(old == null ? "زیادکردنی کڕیار" : "دەستکاریکردنی کڕیار")
            .setView(box)
            .setPositiveButton("پاشەکەوت",(d,w)->{
                String n = name.getText().toString().trim();

                if(n.isEmpty()) {
                    message("تکایە ناوی کڕیار بنووسە");
                    return;
                }

                try {
                    JSONObject c = old == null ? new JSONObject() : old;

                    c.put("name",n);
                    c.put("phone",phone.getText().toString().trim());
                    c.put("address",address.getText().toString().trim());
                    c.put("notes",notes.getText().toString().trim());

                    if(old == null) customers.put(c);

                    saveCustomers();
                    showCustomers();
                    message("زانیاری کڕیار پاشەکەوت کرا");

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
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,52);
        p.setMargins(0,5,0,5);
        e.setLayoutParams(p);
        return e;
    }

    void showCustomers() {
        if(main == null) return;

        while(main.getChildCount()>3) {
            main.removeViewAt(3);
        }

        String query = search == null ? "" :
            search.getText().toString().trim().toLowerCase();

        int shown = 0;

        TextView heading = text(
            "لیستی کڕیاران: "+customers.length(),19,gold);
        heading.setPadding(0,15,0,15);
        main.addView(heading);

        for(int i=0;i<customers.length();i++) {
            final int index = i;
            JSONObject c = customers.optJSONObject(i);
            if(c == null) continue;

            String name = c.optString("name");
            String phone = c.optString("phone");

            if(!name.toLowerCase().contains(query) &&
               !phone.toLowerCase().contains(query)) continue;

            shown++;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(1);
            card.setPadding(16,15,16,15);
            card.setBackground(shape(gray));

            LinearLayout.LayoutParams cp =
                new LinearLayout.LayoutParams(-1,-2);
            cp.setMargins(0,5,0,12);
            main.addView(card,cp);

            TextView n = text("👤 "+name,19,gold);
            card.addView(n);

            addInfo(card,"مۆبایل: "+phone);
            addInfo(card,"ناونیشان: "+c.optString("address"));
            addInfo(card,"تێبینی: "+c.optString("notes"));

            Button edit = new Button(this);
            edit.setText("دەستکاریکردن");
            edit.setTextColor(black);
            edit.setBackground(shape(gold));
            card.addView(edit);

            edit.setOnClickListener(v -> editCustomer(index));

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
                        message("کڕیار سڕایەوە");
                    })
                    .setNegativeButton("نەخێر",null)
                    .show();
            });
        }

        if(shown == 0) {
            TextView empty = text("هیچ کڕیارێک نەدۆزرایەوە",16,white);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0,25,0,25);
            main.addView(empty);
        }
    }

    void addInfo(LinearLayout card,String value) {
        TextView t = text(value,14,white);
        t.setPadding(0,8,0,0);
        card.addView(t);
    }

    void message(String value) {
        Toast.makeText(this,value,Toast.LENGTH_SHORT).show();
    }
}
