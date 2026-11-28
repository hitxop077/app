package p141ei;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String str, String str2, String str3, String str4, MY3jR mY3jR, String str5, String str6) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = str5;
        this.dUI84 = str6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84);
    }

    public final MY3jR eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MY3jR mY3jR = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        String str5 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dUI84;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "SecondPartyInfo(logoUrl=" + this.eszJ2B0a + ", identifier=" + this.aXYSYCVY + ", name=" + this.eLbhX59K + ", mobileNumber=" + this.zDWsfFRp + ", bankDetail=" + this.ivfTYNl + ", fallbackLogoUrl=" + this.osx7Pl0E + ", reportedCustId=" + this.dUI84 + ")";
    }
}
