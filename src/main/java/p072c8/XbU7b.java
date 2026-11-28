package p072c8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public XbU7b(String imageResource, String payAgainName, String str, String payAgainContactNumber, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(imageResource, "imageResource");
        Intrinsics.checkNotNullParameter(payAgainName, "payAgainName");
        Intrinsics.checkNotNullParameter(payAgainContactNumber, "payAgainContactNumber");
        this.eszJ2B0a = imageResource;
        this.aXYSYCVY = payAgainName;
        this.eLbhX59K = str;
        this.zDWsfFRp = payAgainContactNumber;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = str4;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84);
    }

    public final String eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.zDWsfFRp.hashCode()) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dUI84;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "PayAgainItem(imageResource=" + this.eszJ2B0a + ", payAgainName=" + this.aXYSYCVY + ", displayProfileHex=" + this.eLbhX59K + ", payAgainContactNumber=" + this.zDWsfFRp + ", localImageUrl=" + this.ivfTYNl + ", amount=" + this.osx7Pl0E + ", timestamp=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ XbU7b(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7);
    }
}
