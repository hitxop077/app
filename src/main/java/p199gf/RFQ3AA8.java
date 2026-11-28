package p199gf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    public RFQ3AA8(String str, String str2, String str3, boolean z10, String str4, boolean z11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = z10;
        this.ivfTYNl = str4;
        this.osx7Pl0E = z11;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl) && this.osx7Pl0E == rfq3aa8.osx7Pl0E;
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        String str4 = this.ivfTYNl;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.osx7Pl0E);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "CLOutputData(mpin=" + this.eszJ2B0a + ", arqc=" + this.aXYSYCVY + ", bioAuthCred=" + this.eLbhX59K + ", isForgetMpin=" + this.zDWsfFRp + ", accrefId=" + this.ivfTYNl + ", authenticatedByOAuth=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, boolean z10, String str4, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? false : z11);
    }
}
