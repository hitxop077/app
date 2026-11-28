package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WywG0aI {
    public final Uri aXYSYCVY;
    public final boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final com.google.common.base.GU39Hcg rjljd6i;
    public final String zDWsfFRp;

    public WywG0aI(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final QFe8e aXYSYCVY(String str, long j10) {
        return QFe8e.eLbhX59K(this, str, Long.valueOf(j10), true);
    }

    public final QFe8e eLbhX59K(String str, String str2) {
        return QFe8e.zDWsfFRp(this, str, str2, true);
    }

    public final QFe8e eszJ2B0a(String str, double d10) {
        return QFe8e.aXYSYCVY(this, str, Double.valueOf(-3.0d), true);
    }

    public final WywG0aI ivfTYNl() {
        return new WywG0aI(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, true, this.oZ7qYn, this.rjljd6i);
    }

    public final WywG0aI osx7Pl0E() {
        if (!this.eLbhX59K.isEmpty()) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        com.google.common.base.GU39Hcg gU39Hcg = this.rjljd6i;
        if (gU39Hcg == null) {
            return new WywG0aI(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, true, this.osx7Pl0E, this.dUI84, this.oZ7qYn, gU39Hcg);
        }
        throw new IllegalStateException("Cannot skip gservices both always and conditionally");
    }

    public final QFe8e zDWsfFRp(String str, boolean z10) {
        return QFe8e.eszJ2B0a(this, str, Boolean.valueOf(z10), true);
    }

    public WywG0aI(String str, Uri uri, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, com.google.common.base.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = uri;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = z10;
        this.osx7Pl0E = z11;
        this.dUI84 = z12;
        this.oZ7qYn = z13;
        this.rjljd6i = gU39Hcg;
    }
}
