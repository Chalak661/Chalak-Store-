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

public class AccountsActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int panel = Color.rgb(25,27,33);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;
    int gray = Color.LTGRAY;

    LinearLayout list;
    TextView balanceText;
    JSONArray payments;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        payments = StoreData.getPayments(this);
        build();
    }

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(16);
        return d;
    }

    TextView label(String value,int size,int color) {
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

        TextView title = label("💰 قەرز و پارەدان",24,gold);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null,Typeface.BOLD);
        root.addView(title);

        balanceText = label("کۆی قەرز: 0 IQD",19,white);
        balanceText.setGravity(Gravity.CENTER);
        balanceText.setPadding(10,20,10,20);
        balanceText.setBackground(bg(panel));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1,-2);
        bp.setMargins(0,18,0,15);
        root.addView(balanceText,bp);

        Button add = new Button(this);
        add.setText("＋ تۆمارکردنی قەرز / پارەدان");
        add.setTextColor(black);
        add.setBackground(bg(gold));
        root.addView(add);
        add.setOnClickListener(v -> showDialog());

        ScrollView scroll = new ScrollView(this);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        list = new LinearLayout(this);
        list.setOrientation(1);
        scroll.addView(list);

        setContentView(root);
        refresh();
    }

    void showDialog() {
        EditText person = field("ناوی کڕیار یان دابینکەر");
        EditText amount = field("بڕی پارە بە IQD");
        EditText note = field("تێبینی");

        Spinner type = new Spinner(this);
        String[] types = {"قەرزی کڕیار","پارەی وەرگیراو","قەرزی دابینکەر","پارەی دراو"};
        type.setAdapter(new ArrayAdapter<String>(
                this,android.R.layout.simple_spinner_dropdown_item,types));

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(12,5,12,5);
        box.addView(person);
        box.addView(amount);
        box.addView(type);
        box.addView(note);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("تۆمارکردنی مامەڵە")
                .setView(box)
                .setNegativeButton("پاشگەزبوونەوە",null)
                .setPositiveButton("پاشەکەوت",null)
                .create();

        dialog.setOnShowListener(v -> {
            dialog.getButton(-1).setOnClickListener(w -> {
                String p = person.getText().toString().trim();
                String a = amount.getText().toString().trim();

                if (p.isEmpty() || a.isEmpty()) {
                    Toast.makeText(this,"ناو و بڕی پارە پێویستە",Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double value = Double.parseDouble(a);
                    if (value <= 0) throw new Exception();

                    JSONObject obj = new JSONObject();
                    obj.put("person",p);
                    obj.put("amount",value);
                    obj.put("type",type.getSelectedItem().toString());
                    obj.put("note",note.getText().toString().trim());
                    obj.put("date",System.currentTimeMillis());

                    payments.put(obj);

                    if (StoreData.savePayments(this,payments)) {
                        refresh();
                        dialog.dismiss();
                        Toast.makeText(this,"مامەڵە پاشەکەوت کرا",Toast.LENGTH_SHORT).show();
                    } else {
                        payments.remove(payments.length()-1);
                        Toast.makeText(this,"هەڵە لە پاشەکەوتکردن",Toast.LENGTH_SHORT).show();
                    }

                } catch (Exception e) {
                    Toast.makeText(this,"بڕی پارە بە دروستی بنووسە",Toast.LENGTH_SHORT).show();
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

    void refresh() {
        list.removeAllViews();

        double debt = 0;

        for (int i=0;i<payments.length();i++) {
            JSONObject obj = payments.optJSONObject(i);
            if (obj == null) continue;

            String type = obj.optString("type");
            double amount = obj.optDouble("amount",0);

            if (type.equals("قەرزی کڕیار") || type.equals("قەرزی دابینکەر")) {
                debt += amount;
            } else {
                debt -= amount;
            }

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(1);
            card.setPadding(15,14,15,14);
            card.setBackground(bg(panel));

            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1,-2);
            cp.setMargins(0,6,0,6);
            list.addView(card,cp);

            TextView name = label(obj.optString("person"),17,gold);
            name.setTypeface(null,Typeface.BOLD);
            card.addView(name);

            card.addView(label(type,14,white));
            card.addView(label(StoreData.currency(amount),15,white));

            String note = obj.optString("note");
            if (!note.isEmpty()) card.addView(label(note,12,gray));

            Button delete = new Button(this);
            delete.setText("سڕینەوە");
            card.addView(delete);

            final int index = i;
            delete.setOnClickListener(v -> {
                new AlertDialog.Builder(this)
                        .setTitle("سڕینەوە")
                        .setMessage("دڵنیایت؟")
                        .setNegativeButton("نەخێر",null)
                        .setPositiveButton("بەڵێ",(d,w) -> {
                            payments.remove(index);
                            StoreData.savePayments(this,payments);
                            refresh();
                        })
                        .show();
            });
        }

        balanceText.setText("کۆی قەرز: " + StoreData.currency(debt));
    }
}
