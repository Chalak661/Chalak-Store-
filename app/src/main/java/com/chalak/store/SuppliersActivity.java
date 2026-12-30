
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

public class SuppliersActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int panel = Color.rgb(25,27,33);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;
    int gray = Color.LTGRAY;

    LinearLayout list;
    EditText search;
    JSONArray suppliers;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        suppliers = StoreData.getSuppliers(this);
        build();
    }

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void build() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(18,20,18,18);
        root.setBackgroundColor(black);

        ScrollView scroll = new ScrollView(this);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(1);
        scroll.addView(content);

        TextView title = text("🏢 دابینکەرەکان",25,gold);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null,Typeface.BOLD);
        title.setPadding(0,10,0,22);
        content.addView(title);

        Button add = new Button(this);
        add.setText("＋ زیادکردنی دابینکەری نوێ");
        add.setTextColor(black);
        add.setBackground(bg(gold));
        content.addView(add);
        add.setOnClickListener(v -> showSupplierDialog(-1));

        search = new EditText(this);
        search.setHint("گەڕان بە ناوی دابینکەر...");
        search.setHintTextColor(gray);
        search.setTextColor(white);
        search.setSingleLine(true);
        search.setBackground(bg(panel));
        search.setPadding(15,10,15,10);

        LinearLayout.LayoutParams sp =
            new LinearLayout.LayoutParams(-1,-2);
        sp.setMargins(0,18,0,12);
        content.addView(search,sp);

        list = new LinearLayout(this);
        list.setOrientation(1);
        content.addView(list);

        search.addTextChangedListener(new android.text.TextWatcher() {
            public void beforeTextChanged(CharSequence s,int st,int c,int a){}
            public void onTextChanged(CharSequence s,int st,int before,int count){
                showList();
            }
            public void afterTextChanged(android.text.Editable e){}
        });

        setContentView(root);
        showList();
    }

    void showList() {
        list.removeAllViews();

        String q = search.getText().toString().trim();

        for (int i = suppliers.length()-1; i >= 0; i--) {
            JSONObject obj = suppliers.optJSONObject(i);
            if (obj == null) continue;

            String name = obj.optString("name");
            String phone = obj.optString("phone");
            String address = obj.optString("address");

            if (!name.toLowerCase().contains(q.toLowerCase())
                    && !phone.contains(q)) continue;

            final int index = i;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(1);
            card.setPadding(16,15,16,15);
            card.setBackground(bg(panel));

            LinearLayout.LayoutParams cp =
                new LinearLayout.LayoutParams(-1,-2);
            cp.setMargins(0,5,0,8);
            list.addView(card,cp);

            TextView n = text("🏢 " + name,18,gold);
            n.setTypeface(null,Typeface.BOLD);
            card.addView(n);

            TextView p = text("مۆبایل: " + phone,14,white);
            p.setPadding(0,8,0,0);
            card.addView(p);

            TextView a = text("ناونیشان: " + address,13,gray);
            a.setPadding(0,5,0,0);
            card.addView(a);

            LinearLayout buttons = new LinearLayout(this);
            buttons.setGravity(Gravity.RIGHT);
            buttons.setPadding(0,12,0,0);
            card.addView(buttons);

            Button edit = new Button(this);
            edit.setText("دەستکاری");
            edit.setTextSize(12);
            buttons.addView(edit);
            edit.setOnClickListener(v -> showSupplierDialog(index));

            Button delete = new Button(this);
            delete.setText("سڕینەوە");
            delete.setTextSize(12);
            buttons.addView(delete);
            delete.setOnClickListener(v -> confirmDelete(index));
        }

        if (list.getChildCount() == 0) {
            TextView empty = text("هیچ دابینکەرێک نەدۆزرایەوە",15,gray);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0,30,0,30);
            list.addView(empty);
        }
    }

    void showSupplierDialog(int index) {
        boolean editing = index >= 0;

        EditText name = field("ناوی دابینکەر");
        EditText phone = field("ژمارەی مۆبایل");
        EditText address = field("ناونیشان");

        if (editing) {
            JSONObject old = suppliers.optJSONObject(index);
            if (old != null) {
                name.setText(old.optString("name"));
                phone.setText(old.optString("phone"));
                address.setText(old.optString("address"));
            }
        }

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(15,5,15,5);
        box.addView(name);
        box.addView(phone);
        box.addView(address);

        AlertDialog dialog = new AlertDialog.Builder(this)
            .setTitle(editing ? "دەستکاریکردنی دابینکەر" : "دابینکەری نوێ")
            .setView(box)
            .setNegativeButton("پاشگەزبوونەوە",null)
            .setPositiveButton("پاشەکەوت",null)
            .create();

        dialog.setOnShowListener(v -> {
            dialog.getButton(-1).setOnClickListener(w -> {
                String n = name.getText().toString().trim();

                if (n.isEmpty()) {
                    name.setError("ناوی دابینکەر پێویستە");
                    return;
                }

                JSONObject obj = new JSONObject();

                try {
                    obj.put("name",n);
                    obj.put("phone",phone.getText().toString().trim());
                    obj.put("address",address.getText().toString().trim());

                    if (editing) {
                        suppliers.put(index,obj);
                    } else {
                        suppliers.put(obj);
                    }

                    if (StoreData.saveSuppliers(this,suppliers)) {
                        showList();
                        dialog.dismiss();
                        Toast.makeText(this,"پاشەکەوت کرا",Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this,"هەڵە لە پاشەکەوتکردن",Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception e) {
                    Toast.makeText(this,"هەڵە ڕوویدا",Toast.LENGTH_SHORT).show();
                }
            });
        });

        dialog.show();
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(gray);
        e.setSingleLine(true);
        return e;
    }

    void confirmDelete(int index) {
        new AlertDialog.Builder(this)
            .setTitle("سڕینەوە")
            .setMessage("دڵنیایت لە سڕینەوەی ئەم دابینکەرە؟")
            .setNegativeButton("نەخێر",null)
            .setPositiveButton("بەڵێ",(d,w) -> {
                suppliers.remove(index);
                StoreData.saveSuppliers(this,suppliers);
                showList();
            })
            .show();
    }
}
