package p563se;

import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final LruCache aXYSYCVY = new LruCache(200);
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY() {
        aXYSYCVY.evictAll();
    }

    public final void eLbhX59K(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        zDWsfFRp(i10, value);
    }

    public final String eszJ2B0a(int i10) {
        String str = (String) aXYSYCVY.get(Integer.valueOf(i10));
        if (str != null) {
            return str.toString();
        }
        return null;
    }

    public final void zDWsfFRp(int i10, String str) {
        synchronized (GU39Hcg.class) {
        }
    }
}
