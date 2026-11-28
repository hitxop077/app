package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VVpVRy {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final String osx7Pl0E;
    public final double zDWsfFRp;

    public VVpVRy(String title, int i10, int i11, double d10, int i12, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = title;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = d10;
        this.ivfTYNl = i12;
        this.osx7Pl0E = str;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vVpVRy.eszJ2B0a) && this.aXYSYCVY == vVpVRy.aXYSYCVY && this.eLbhX59K == vVpVRy.eLbhX59K && Double.compare(this.zDWsfFRp, vVpVRy.zDWsfFRp) == 0 && this.ivfTYNl == vVpVRy.ivfTYNl && Intrinsics.areEqual(this.osx7Pl0E, vVpVRy.osx7Pl0E);
    }

    public final double eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + Double.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl)) * 31;
        String str = this.osx7Pl0E;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final int osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "SpendSummaryItem(title=" + this.eszJ2B0a + ", titleRes=" + this.aXYSYCVY + ", colorRes=" + this.eLbhX59K + ", amount=" + this.zDWsfFRp + ", txnCount=" + this.ivfTYNl + ", titleForPulse=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public /* synthetic */ VVpVRy(String str, int i10, int i11, double d10, int i12, String str2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? -1 : i10, i11, d10, (i13 & 16) != 0 ? 0 : i12, (i13 & 32) != 0 ? null : str2);
    }
}
