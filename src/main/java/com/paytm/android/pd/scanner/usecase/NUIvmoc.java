package com.paytm.android.pd.scanner.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class NUIvmoc {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public NUIvmoc(String str, String initial, String bgColorHex, String textColorHex) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        Intrinsics.checkNotNullParameter(bgColorHex, "bgColorHex");
        Intrinsics.checkNotNullParameter(textColorHex, "textColorHex");
        this.eszJ2B0a = str;
        this.aXYSYCVY = initial;
        this.eLbhX59K = bgColorHex;
        this.zDWsfFRp = textColorHex;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, nUIvmoc.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "RecentBubbleData(imageUrl=" + this.eszJ2B0a + ", initial=" + this.aXYSYCVY + ", bgColorHex=" + this.eLbhX59K + ", textColorHex=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
