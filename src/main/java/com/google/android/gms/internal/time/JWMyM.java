package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JWMyM {
    public final S9Hj6Bxi aXYSYCVY;
    public final int eszJ2B0a;

    public JWMyM(S9Hj6Bxi s9Hj6Bxi, int i10) {
        if (s9Hj6Bxi == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i10 >= 0) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = s9Hj6Bxi;
        } else {
            throw new IllegalArgumentException("invalid index: " + i10);
        }
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final S9Hj6Bxi eLbhX59K() {
        return this.aXYSYCVY;
    }

    public abstract void eszJ2B0a(GOAYge gOAYge, Object obj);

    public final void zDWsfFRp(GOAYge gOAYge, Object[] objArr) {
        int i10 = this.eszJ2B0a;
        if (i10 >= objArr.length) {
            gOAYge.zDWsfFRp();
            return;
        }
        Object obj = objArr[i10];
        if (obj != null) {
            eszJ2B0a(gOAYge, obj);
        } else {
            gOAYge.ivfTYNl();
        }
    }
}
