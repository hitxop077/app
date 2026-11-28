package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LksRT6 {
    public final String aXYSYCVY;
    public final ZKBAd eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    public LksRT6(String name, String str, ZKBAd list, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "list");
        this.eszJ2B0a = name;
        this.aXYSYCVY = str;
        this.eLbhX59K = list;
        this.zDWsfFRp = z10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lksRT6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lksRT6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lksRT6.eLbhX59K) && this.zDWsfFRp == lksRT6.zDWsfFRp;
    }

    public final ZKBAd eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "HomeViewPagerPage(name=" + this.eszJ2B0a + ", nameKey=" + this.aXYSYCVY + ", list=" + this.eLbhX59K + ", showBackToTopArrow=" + this.zDWsfFRp + ")";
    }
}
