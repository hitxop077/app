package p497q7;

import android.content.Context;
import android.graphics.Typeface;
import java.util.Hashtable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class D4KLUvX {
    public static final Hashtable eszJ2B0a = new Hashtable();

    public static Typeface eszJ2B0a(Context context, String str) {
        Typeface typeface;
        Hashtable hashtable = eszJ2B0a;
        synchronized (hashtable) {
            if (!hashtable.containsKey(str)) {
                try {
                    hashtable.put(str, Typeface.createFromAsset(context.getAssets(), str));
                } catch (Exception unused) {
                    return null;
                }
            }
            typeface = (Typeface) hashtable.get(str);
        }
        return typeface;
    }
}
