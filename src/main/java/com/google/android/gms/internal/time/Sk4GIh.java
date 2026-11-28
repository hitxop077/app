package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Sk4GIh {
    public static final C7hy1o eLbhX59K = new Wl27nX2();
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean();
    public final AtomicInteger aXYSYCVY = new AtomicInteger();

    public /* synthetic */ Sk4GIh(UhFXwfhx uhFXwfhx) {
    }

    public static int eszJ2B0a(OTtpwH oTtpwH, FOuNY fOuNY, XVd5q xVd5q) {
        Sk4GIh sk4GIh = (Sk4GIh) eLbhX59K.aXYSYCVY(fOuNY, xVd5q);
        int iIncrementAndGet = sk4GIh.aXYSYCVY.incrementAndGet();
        if (oTtpwH == OTtpwH.eszJ2B0a || !sk4GIh.eszJ2B0a.compareAndSet(false, true)) {
            return -1;
        }
        try {
            oTtpwH.eszJ2B0a();
            sk4GIh.eszJ2B0a.set(false);
            sk4GIh.aXYSYCVY.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th2) {
            sk4GIh.eszJ2B0a.set(false);
            throw th2;
        }
    }
}
