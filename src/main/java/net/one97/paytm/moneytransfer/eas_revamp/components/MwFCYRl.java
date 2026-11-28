package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MwFCYRl {
    public final String aXYSYCVY;
    public final Integer eLbhX59K;
    public final Drawable eszJ2B0a;

    public MwFCYRl(Drawable drawable, String str, Integer num) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = str;
        this.eLbhX59K = num;
    }

    public final Integer aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MwFCYRl)) {
            return false;
        }
        MwFCYRl mwFCYRl = (MwFCYRl) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mwFCYRl.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mwFCYRl.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mwFCYRl.eLbhX59K);
    }

    public final Drawable eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "LoadedResult(drawable=" + this.eszJ2B0a + ", sourceUrl=" + this.aXYSYCVY + ", localResourceId=" + this.eLbhX59K + ")";
    }
}
