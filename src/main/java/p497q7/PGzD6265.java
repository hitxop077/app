package p497q7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PGzD6265 {
    public static final PGzD6265 eszJ2B0a = new PGzD6265();
    public static final List aXYSYCVY = new ArrayList();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it2 = aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(message);
        }
    }

    public final void eLbhX59K(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY.remove(listener);
    }

    public final void eszJ2B0a(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY.add(listener);
    }
}
