package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ANa7XE extends OTtpwH {
    public static final C7hy1o zDWsfFRp = new HUwff();
    public final AtomicLong eLbhX59K = new AtomicLong(-1);

    public static OTtpwH eLbhX59K(XVd5q xVd5q, FOuNY fOuNY, long j10) {
        android.support.v4.media.MY3jR.eszJ2B0a(xVd5q.eLbhX59K(FtzTzIH2.zDWsfFRp));
        return null;
    }

    @Override // com.google.android.gms.internal.time.OTtpwH
    public final void eszJ2B0a() {
        this.eLbhX59K.set(Math.max(-this.eLbhX59K.get(), 0L));
    }
}
