package btgy23u;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;
import y4gxcc7c.AAnYcst;
import y4gxcc7c.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static boolean eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Set aXYSYCVY = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: btgy23u.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RunnableC0773MY3jR implements Runnable {
        public final /* synthetic */ Throwable njNibPNp;

        public RunnableC0773MY3jR(Throwable th2) {
            this.njNibPNp = th2;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException(this.njNibPNp);
        }
    }

    public static final void aXYSYCVY(Throwable th2, Object o10) {
        Intrinsics.checkNotNullParameter(o10, "o");
        if (eLbhX59K) {
            aXYSYCVY.add(o10);
            if (O5Z56VT6.mTWLV()) {
                AAnYcst.eLbhX59K(th2);
                RFQ3AA8.MY3jR mY3jR = RFQ3AA8.MY3jR.eszJ2B0a;
                RFQ3AA8.MY3jR.aXYSYCVY(th2, RFQ3AA8.EnumC2354RFQ3AA8.CrashShield).dUI84();
            }
            ivfTYNl(th2);
        }
    }

    public static final boolean eLbhX59K() {
        return false;
    }

    public static final void eszJ2B0a() {
        eLbhX59K = true;
    }

    public static final void ivfTYNl(Throwable th2) {
        if (eLbhX59K()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0773MY3jR(th2));
        }
    }

    public static final boolean zDWsfFRp(Object o10) {
        Intrinsics.checkNotNullParameter(o10, "o");
        return aXYSYCVY.contains(o10);
    }
}
