
package com.chalak.store;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int card = Color.rgb(29,30,37);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;

    LinearLayout main;
    SharedPreferences prefs;
    JSONArray products;

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView txt(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }

    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextSize(16);
        b.setTextColor(black);
        b.setBackground(shape(gold,20));
        return b;
    }

    EditText field(String hint, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.LTGRAY);
        e.setTextSize(16);
        e.setInputType(type);
        e.setPadding(18,10,18,10);
        e.setBackground(shape(card,15));
        return e;
    }

    void saveProducts() {
        prefs.edit().putString(
            "products",products.toString()
        ).apply();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("ChalakData",MODE_PRIVATE);

        try {
            products = new JSONArray(
                prefs.getString("products","[]")
            );
        } catch(Exception e) {
            products = new JSONArray();
        }

        home();
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(black);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20,25,20,25);

        scroll.addView(main);
        setContentView(scroll);

        TextView heading = txt(title,25,gold);
        heading.setGravity(Gravity.CENTER);
        main.addView(heading);
    }

    void home() {
        setup("CHALAK STORE");

        TextView subtitle = txt(
            "سیستەمی کۆگا و فرۆشگا",16,white);
        subtitle.setGravity(Gravity.CENTER);
        main.addView(subtitle);

        TextView welcome = txt(
            "بەخێربێیت 👋",24,white);
        welcome.setPadding(0,35,0,20);
        main.addView(welcome);

        addHomeButton("📦  کۆگا و کاڵاکان",
            "بەڕێوەبردنی کاڵاکان",()->inventory());

        addHomeButton("🛒  فرۆشتن",
            "تۆمارکردنی فرۆشتن",()->message("فرۆشتن"));

        addHomeButton("📥  کڕین",
            "تۆمارکردنی کڕین",()->message("کڕین"));

        addHomeButton("👥  کڕیارەکان",
            "بەڕێوەبردنی کڕیار",()->message("کڕیارەکان"));

        addHomeButton("🏢  دابینکەرەکان",
            "بەڕێوەبردنی دابینکەر",()->message("دابینکەرەکان"));

        addHomeButton("💰  حسابات",
            "حسابی پارە و قەرز",()->message("حسابات"));

        addHomeButton("📊  ڕاپۆرتەکان",
            "ڕاپۆرتی کۆگا و فرۆشتن",()->message("ڕاپۆرتەکان"));
    }

    void addHomeButton(String title,String desc,Runnable action) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18,17,18,17);
        box.setBackground(shape(card,20));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin = 14;
        main.addView(box,p);

        box.addView(txt(title,21,gold));
        box.addView(txt(desc,14,white));

        box.setOnClickListener(v->action.run());
    }

    void inventory() {
        setup("📦  کۆگا و کاڵاکان");

        Button back = button("گەڕانەوە");
        main.addView(back);
        back.setOnClickListener(v->home());

        TextView count = txt(
            "کۆی کاڵاکان: "+products.length(),19,white);
        count.setPadding(0,25,0,20);
        main.addView(count);

        Button add = button("+ زیادکردنی کاڵای نوێ");
        main.addView(add);
        add.setOnClickListener(v->addProduct());

        View gap = new View(this);
        main.addView(gap,new LinearLayout.LayoutParams(1,20));

        for(int i=0;i<products.length();i++) {
            try {
                JSONObject item = products.getJSONObject(i);
                showProduct(item);
            } catch(Exception e) {}
        }
    }

    void addProduct() {

        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(15,10,15,10);

        EditText name = field("ناوی کاڵا",
            1);
        EditText code = field("کۆدی کاڵا",
            1);
        EditText buy = field("نرخی کڕین",
            8194);
        EditText sell = field("نرخی فرۆشتن",
            8194);
        EditText qty = field("ژمارەی کاڵا",
            2);

        form.addView(name);
        form.addView(code);
        form.addView(buy);
        form.addView(sell);
        form.addView(qty);

        AlertDialog dialog = new AlertDialog.Builder(this)
            .setTitle("زیادکردنی کاڵا")
            .setView(form)
            .setNegativeButton("داخستن",null)
            .setPositiveButton("پاشەکەوتکردن",null)
            .create();

        dialog.setOnShowListener(v->{
            dialog.getButton(-1).setOnClickListener(w->{
                String n=name.getText().toString().trim();
                String c=code.getText().toString().trim();
                String b=buy.getText().toString().trim();
                String s=sell.getText().toString().trim();
                String q=qty.getText().toString().trim();

                if(n.isEmpty()||b.isEmpty()||
                   s.isEmpty()||q.isEmpty()) {
                    Toast.makeText(this,
                        "تکایە زانیارییەکان پڕ بکەرەوە",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    JSONObject item = new JSONObject();
                    item.put("name",n);
                    item.put("code",c);
                    item.put("buy",Double.parseDouble(b));
                    item.put("sell",Double.parseDouble(s));
                    item.put("qty",Integer.parseInt(q));

                    products.put(item);
                    saveProducts();

                    dialog.dismiss();
                    inventory();

                } catch(Exception e) {
                    Toast.makeText(this,
                        "نرخ و ژمارەکان بە دروستی بنووسە",
                        Toast.LENGTH_SHORT).show();
                }
            });
        });

        dialog.show();
    }

    void showProduct(JSONObject item) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18,15,18,15);
        box.setBackground(shape(card,20));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin=14;
        main.addView(box,p);

        box.addView(txt(
            "📦  "+item.optString("name"),21,gold));

        box.addView(txt(
            "کۆد: "+item.optString("code"),14,white));

        box.addView(txt(
            "نرخی کڕین: "+item.optDouble("buy"),15,white));

        box.addView(txt(
            "نرخی فرۆشتن: "+item.optDouble("sell"),15,white));

        box.addView(txt(
            "ژمارەی بەردەست: "+item.optInt("qty"),17,gold));

        Button delete = button("سڕینەوەی کاڵا");
        box.addView(delete);

        delete.setOnClickListener(v->{
            new AlertDialog.Builder(this)
                .setTitle("سڕینەوە")
                .setMessage("ئایا دڵنیایت لە سڕینەوەی ئەم کاڵایە؟")
                .setNegativeButton("نەخێر",null)
                .setPositiveButton("بەڵێ",(d,w)->{
                    JSONArray updated = new JSONArray();

                    for(int i=0;i<products.length();i++) {
                        JSONObject x=products.optJSONObject(i);
                        if(x!=null && x!=item) {
                            updated.put(x);
                        }
                    }

                    products=updated;
                    saveProducts();
                    inventory();
                }).show();
        });
    }

    void message(String value) {
        Toast.makeText(this,
            value+" لە هەنگاوی داهاتوودا زیاد دەکرێت",
            Toast.LENGTH_SHORT).show();
    }
}
