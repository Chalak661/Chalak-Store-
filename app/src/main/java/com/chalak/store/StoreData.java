
package com.chalak.store;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;

public class StoreData {

    private static final String DATA = "ChalakData";
    private static final String SALES = "ChalakSales";

    private static SharedPreferences data(Context c) {
        return c.getSharedPreferences(DATA, Context.MODE_PRIVATE);
    }

    private static SharedPreferences sales(Context c) {
        return c.getSharedPreferences(SALES, Context.MODE_PRIVATE);
    }

    public static JSONArray getArray(Context c, String key) {
        try {
            return new JSONArray(data(c).getString(key, "[]"));
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public static boolean saveArray(
            Context c, String key, JSONArray array) {
        return data(c).edit()
                .putString(key, array.toString())
                .commit();
    }

    public static JSONArray getProducts(Context c) {
        return getArray(c, "products");
    }

    public static boolean saveProducts(Context c, JSONArray array) {
        return saveArray(c, "products", array);
    }

    public static JSONArray getCustomers(Context c) {
        return getArray(c, "customers");
    }

    public static boolean saveCustomers(Context c, JSONArray array) {
        return saveArray(c, "customers", array);
    }

    public static JSONArray getSuppliers(Context c) {
        return getArray(c, "suppliers");
    }

    public static boolean saveSuppliers(Context c, JSONArray array) {
        return saveArray(c, "suppliers", array);
    }

    public static JSONArray getSales(Context c) {
        try {
            return new JSONArray(
                    sales(c).getString("items", "[]"));
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public static boolean saveSales(Context c, JSONArray array) {
        return sales(c).edit()
                .putString("items", array.toString())
                .commit();
    }

    public static JSONArray getPurchases(Context c) {
        return getArray(c, "purchases");
    }

    public static boolean savePurchases(Context c, JSONArray array) {
        return saveArray(c, "purchases", array);
    }

    public static JSONArray getExpenses(Context c) {
        return getArray(c, "expenses");
    }

    public static boolean saveExpenses(Context c, JSONArray array) {
        return saveArray(c, "expenses", array);
    }

    public static JSONArray getPayments(Context c) {
        return getArray(c, "payments");
    }

    public static boolean savePayments(Context c, JSONArray array) {
        return saveArray(c, "payments", array);
    }

    public static String currency(double amount) {
        return String.format(
                java.util.Locale.US,
                "%,.0f IQD",
                amount
        );
    }
}
