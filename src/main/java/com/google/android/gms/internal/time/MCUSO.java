package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MCUSO extends OTtpwH {
    public static final C7hy1o zDWsfFRp = new OhhnIqrf();
    public final AtomicLong eLbhX59K = new AtomicLong(2147483647L);

    public static OTtpwH eLbhX59K(XVd5q xVd5q, FOuNY fOuNY) {
        Integer num = (Integer) xVd5q.eLbhX59K(FtzTzIH2.aXYSYCVY);
        if (num == null) {
            return null;
        }
        MCUSO mcuso = (MCUSO) zDWsfFRp.aXYSYCVY(fOuNY, xVd5q);
        return mcuso.eLbhX59K.incrementAndGet() >= ((long) num.intValue()) ? mcuso : OTtpwH.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.time.OTtpwH
    public final void eszJ2B0a() {
        this.eLbhX59K.set(0L);
    }
}
