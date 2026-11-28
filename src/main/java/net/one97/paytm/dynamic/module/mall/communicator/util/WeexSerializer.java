package net.one97.paytm.dynamic.module.mall.communicator.util;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WeexSerializer {
    private static String TAG = "WeexSerializer";

    public static <T> T convertToPojo(String str, Class<T> cls) {
        try {
            return (T) new Gson().fromJson(str, (Class) cls);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static Boolean getBoolean(HashMap<String, Object> map, String str) {
        return Boolean.valueOf(Boolean.parseBoolean(getString(map, str)));
    }

    public static int getInteger(HashMap<String, Object> map, String str) {
        return parseInteger(getString(map, str));
    }

    public static <T> T getMallModel(Object obj, Class<T> cls) {
        return (T) convertToPojo(JsonSerializer.toJson(obj), (Class) cls);
    }

    public static <T> T getModel(HashMap<String, Object> map, String str, Class<T> cls) {
        if (hasKey(map, str)) {
            return (T) convertToPojo(String.valueOf(map.get(str)), (Class) cls);
        }
        return null;
    }

    public static String getString(HashMap<String, Object> map, String str) {
        return hasKey(map, str) ? String.valueOf(map.get(str)) : "";
    }

    private static boolean hasKey(HashMap<String, Object> map, String str) {
        return map != null && map.containsKey(str);
    }

    private static int parseInteger(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            e10.getMessage();
            return 0;
        }
    }

    public static <T> T getModel(HashMap<String, Object> map, String str, Type type) {
        if (hasKey(map, str)) {
            return (T) convertToPojo(String.valueOf(map.get(str)), type);
        }
        return null;
    }

    public static <T> T convertToPojo(String str, Type type) {
        try {
            return (T) new Gson().fromJson(str, type);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
