package com.fxn.stash;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.lang.reflect.Type;

public class Stash {
    private static SharedPreferences sp;
    private static Gson gson = new Gson();

    public static void init(Context context) {
        sp = context.getSharedPreferences("stash", Context.MODE_PRIVATE);
    }

    public static void put(String key, boolean value) {
        if (sp == null)
            return;
        sp.edit().putBoolean(key, value).apply();
    }

    public static boolean getBoolean(String key, boolean def) {
        if (sp == null)
            return def;
        return sp.getBoolean(key, def);
    }

    public static void put(String key, Object object) {
        if (sp == null)
            return;
        sp.edit().putString(key, gson.toJson(object)).apply();
    }

    public static <T> T getObject(String key, Class<T> clazz) {
        if (sp == null)
            return null;
        String json = sp.getString(key, null);
        if (json == null)
            return null;
        return gson.fromJson(json, clazz);
    }

    public static <T> ArrayList<T> getArrayList(String key, Class<T> clazz) {
        if (sp == null)
            return new ArrayList<>();
        String json = sp.getString(key, null);
        if (json == null)
            return new ArrayList<>();

        Type type = TypeToken.getParameterized(ArrayList.class, clazz).getType();
        return gson.fromJson(json, type);
    }

    // Additional commonly used methods helper
    public static void put(String key, String value) {
        if (sp == null)
            return;
        sp.edit().putString(key, value).apply();
    }

    public static String getString(String key) {
        if (sp == null)
            return "";
        return sp.getString(key, "");
    }

    public static int getInt(String key) {
        if (sp == null)
            return 0;
        return sp.getInt(key, 0);
    }

    public static void clear(String key) {
        if (sp == null)
            return;
        sp.edit().remove(key).apply();
    }
}
