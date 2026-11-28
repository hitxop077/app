package p687wi;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static volatile Pair aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final CopyOnWriteArrayList eLbhX59K = new CopyOnWriteArrayList();
    public static final int zDWsfFRp = 8;

    public final Pair aXYSYCVY() {
        return aXYSYCVY;
    }

    public final void eLbhX59K() {
        Iterator it2 = eLbhX59K.iterator();
        while (it2.hasNext()) {
            try {
                ((Function0) it2.next()).invoke();
            } catch (Throwable unused) {
            }
        }
    }

    public final void eszJ2B0a(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        eLbhX59K.add(listener);
    }

    public final synchronized void ivfTYNl(float f10, float f11) {
        if (!Float.isInfinite(f10) && !Float.isNaN(f10) && !Float.isInfinite(f11) && !Float.isNaN(f11) && f10 > 0.0f && f11 > 0.0f) {
            aXYSYCVY = new Pair(Float.valueOf(f10), Float.valueOf(f11));
        }
    }

    public final void zDWsfFRp(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        eLbhX59K.remove(listener);
    }
}
