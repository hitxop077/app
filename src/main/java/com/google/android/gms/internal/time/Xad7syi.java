package com.google.android.gms.internal.time;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xad7syi extends OTtpwH {
    public final AtomicInteger eLbhX59K = new AtomicInteger();
    public static final C7hy1o zDWsfFRp = new QeEV5ji();
    public static final ThreadLocal ivfTYNl = new S104V();

    public static OTtpwH eLbhX59K(XVd5q xVd5q, FOuNY fOuNY) {
        Integer num = (Integer) xVd5q.eLbhX59K(FtzTzIH2.eLbhX59K);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        Xad7syi xad7syi = (Xad7syi) zDWsfFRp.aXYSYCVY(fOuNY, xVd5q);
        return (((Random) ivfTYNl.get()).nextInt(num.intValue()) == 0 ? xad7syi.eLbhX59K.incrementAndGet() : xad7syi.eLbhX59K.get()) > 0 ? xad7syi : OTtpwH.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.time.OTtpwH
    public final void eszJ2B0a() {
        this.eLbhX59K.decrementAndGet();
    }
}
