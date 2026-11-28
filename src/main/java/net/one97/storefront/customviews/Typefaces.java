package net.one97.storefront.customviews;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Typefaces {
    private static final HashMap<String, Typeface> cache = new HashMap<>();

    private Typefaces() {
    }

    public static Typeface get(Context context, String str) {
        Typeface typeface;
        HashMap<String, Typeface> map = cache;
        synchronized (map) {
            if (!map.containsKey(str)) {
                try {
                    map.put(str, Typeface.createFromAsset(context.getAssets(), str));
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                    return null;
                }
            }
            typeface = map.get(str);
        }
        return typeface;
    }
}
