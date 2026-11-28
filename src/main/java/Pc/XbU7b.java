package Pc;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final Drawable eszJ2B0a;
    public final Integer ivfTYNl;
    public final Integer osx7Pl0E;
    public final Integer zDWsfFRp;

    public XbU7b(Drawable drawable, String str, boolean z10, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(str, aOrlEQzSQza.gwGNJRHz);
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = str;
        this.eLbhX59K = z10;
        this.zDWsfFRp = num;
        this.ivfTYNl = num2;
        this.osx7Pl0E = num3;
    }

    public final Integer aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Drawable eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E);
    }

    public final boolean eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        Drawable drawable = this.eszJ2B0a;
        int iHashCode = (((((drawable == null ? 0 : drawable.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        Integer num = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.osx7Pl0E;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.ivfTYNl;
    }

    public final Integer osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "OverflowMenuItem(icon=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", applyColor=" + this.eLbhX59K + ", bgColor=" + this.zDWsfFRp + ", titleColor=" + this.ivfTYNl + ", titleTypeface=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ XbU7b(Drawable drawable, String str, boolean z10, Integer num, Integer num2, Integer num3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : drawable, str, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : num3);
    }
}
