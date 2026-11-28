package net.one97.paytm.storefront;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public static Object aXYSYCVY(Object obj, Class cls) {
        return eszJ2B0a(ivfTYNl(obj), cls);
    }

    public static Object eszJ2B0a(String str, Class cls) {
        try {
            return eLbhX59K(new Gson().fromJson(str, cls), str);
        } catch (JsonSyntaxException e10) {
            e10.getMessage();
            return null;
        } catch (Exception e11) {
            e11.getMessage();
            return null;
        }
    }

    public static String ivfTYNl(Object obj) {
        return new Gson().toJson(obj);
    }

    public static String zDWsfFRp(Object obj) {
        return new Gson().toJson(obj);
    }

    public static Object eLbhX59K(Object obj, String str) {
        return obj;
    }
}
