package com.chalak.store;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

import org.json.JSONArray;
import org.json.JSONObject;

public class ReportsActivity extends Activity {

    int black = Color.rgb(13,14,18);
    int panel = Color.rgb(25,27,33);
    int gold = Color.rgb(225,180,75);
    int white = Color.WHITE;
    int gray = Color.LTGRAY;

    LinearLayout content;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(17);
        return d;
    }

    TextView text(String s,int size,int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void build() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(18,20,18,18);
        root.setBackgroundColor(black);

        TextView title = text("📊 ڕاپۆرتەکانی کاروبار",24,gold);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null,Typeface.BOLD);
        title.setPadding(0,8,0,20);
        root.addView(title);

        ScrollView scroll = new ScrollView(this);
        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        content = new LinearLayout(this);
        content.setOrientation(1);
        scroll.addView(content);

        Button refresh = new Button(this);
        refresh.setText("نوێکردنەوەی ڕاپۆرت");
        refresh.setTextColor(black);
        refresh.setBackground(bg(gold));
        root.addView(refresh);
        refresh.setOnClickListener(v -> loadReports());

        setContentView(root);
        loadReports();
    }

    void addCard(String title,String value) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(1);
        card.setPadding(17,15,17,15);
        card.setBackground(bg(panel));

        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,5,0,8);
        content.addView(card,p);

        TextView t = text(title,14,gray);
        card.addView(t);

        TextView v = text(value,21,gold);
        v.setTypeface(null,Typeface.BOLD);
        v.setPadding(0,6,0,0);
        card.addView(v);
    }

    void loadReports() {
        content.removeAllViews();

        JSONArray sales = StoreData.getSales(this);
        JSONArray purchases = StoreData.getPurchases(this);
        JSONArray expenses = StoreData.getExpenses(this);

        double totalSales = 0;
        double totalPurchases = 0;
        double totalExpenses = 0;
        double estimatedCost = 0;

        for (int i=0;i<sales.length();i++) {
            JSONObject o = sales.optJSONObject(i);
            if (o == null) continue;

            totalSales += o.optDouble("total",0);
            estimatedCost += o.optDouble("cost",0);
        }

        for (int i=0;i<purchases.length();i++) {
            JSONObject o = purchases.optJSONObject(i);
            if (o == null) continue;
            totalPurchases += o.optDouble("total",0);
        }

        for (int i=0;i<expenses.length();i++) {
            JSONObject o = expenses.optJSONObject(i);
            if (o == null) continue;
            totalExpenses += o.optDouble("amount",0);
        }

        double profit = totalSales - estimatedCost - totalExpenses;

        addCard("کۆی فرۆشتن",StoreData.currency(totalSales));
        addCard("کۆی کڕین",StoreData.currency(totalPurchases));
        addCard("کۆی خەرجی",StoreData.currency(totalExpenses));
        addCard("قازانجی خەمڵێنراو",StoreData.currency(profit));

        addCard("ژمارەی مامەڵەکانی فرۆشتن",
                String.valueOf(sales.length()));

        addCard("ژمارەی مامەڵەکانی کڕین",
                String.valueOf(purchases.length()));

        addCard("ژمارەی خەرجییەکان",
                String.valueOf(expenses.length()));

        TextView note = text(
                "تێبینی: وردی قازانج پەیوەستە بە تۆمارکردنی نرخی کڕین لە مامەڵەی فرۆشتندا.",
                12,gray
        );
        note.setPadding(5,15,5,20);
        content.addView(note);
    }
}
