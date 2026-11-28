package Uk;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p054bl.LNd998w;
import p054bl.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static RFQ3AA8 aXYSYCVY;
    public static p144el.MY3jR eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final int zDWsfFRp = 8;

    public final p144el.MY3jR aXYSYCVY(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (eLbhX59K == null) {
            synchronized (p144el.MY3jR.class) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new p144el.MY3jR(eszJ2B0a.eszJ2B0a(appContext));
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        p144el.MY3jR mY3jR = eLbhX59K;
        Intrinsics.checkNotNull(mY3jR);
        return mY3jR;
    }

    public final RFQ3AA8 eszJ2B0a(Context context) {
        if (aXYSYCVY == null) {
            synchronized (LNd998w.class) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = new LNd998w(context);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        RFQ3AA8 rfq3aa8 = aXYSYCVY;
        Intrinsics.checkNotNull(rfq3aa8);
        return rfq3aa8;
    }
}
