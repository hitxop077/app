package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class EcP69 {
    public static final EcP69 eszJ2B0a = new JmDWKvbs();

    public /* synthetic */ EcP69(SUkpKn2 sUkpKn2) {
    }

    public static EcP69 zDWsfFRp(XVd5q xVd5q, XVd5q xVd5q2) {
        int iEszJ2B0a = xVd5q2.eszJ2B0a();
        if (iEszJ2B0a == 0) {
            return eszJ2B0a;
        }
        SUkpKn2 sUkpKn2 = null;
        return iEszJ2B0a <= 28 ? new EmRtIy(xVd5q, xVd5q2, sUkpKn2) : new LoLNhIF(xVd5q, xVd5q2, sUkpKn2);
    }

    public abstract Set aXYSYCVY();

    public abstract void eLbhX59K(Pjwub pjwub, Object obj);

    public abstract int eszJ2B0a();
}
