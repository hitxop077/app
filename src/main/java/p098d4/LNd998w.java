package p098d4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final RFQ3AA8 dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;

    public LNd998w(String str, String title, String subtitle, String str2, String chevronUrl, String str3, RFQ3AA8 urlType, String str4, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(chevronUrl, "chevronUrl");
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        this.eszJ2B0a = str;
        this.aXYSYCVY = title;
        this.eLbhX59K = subtitle;
        this.zDWsfFRp = str2;
        this.ivfTYNl = chevronUrl;
        this.osx7Pl0E = str3;
        this.dUI84 = urlType;
        this.oZ7qYn = str4;
        this.rjljd6i = z10;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String dUI84() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && this.dUI84 == lNd998w.dUI84 && Intrinsics.areEqual(this.oZ7qYn, lNd998w.oZ7qYn) && this.rjljd6i == lNd998w.rjljd6i;
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str2 = this.zDWsfFRp;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
        String str3 = this.osx7Pl0E;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.dUI84.hashCode()) * 31;
        String str4 = this.oZ7qYn;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.rjljd6i);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final RFQ3AA8 oZ7qYn() {
        return this.dUI84;
    }

    public final String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final boolean rjljd6i() {
        return this.rjljd6i;
    }

    public String toString() {
        return "Widget(logoUrl=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", subtitle=" + this.eLbhX59K + ", deeplink=" + this.zDWsfFRp + ", chevronUrl=" + this.ivfTYNl + ", methodName=" + this.osx7Pl0E + ", urlType=" + this.dUI84 + ", eventActionKey=" + this.oZ7qYn + ", isOfSelfTransfer=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ LNd998w(String str, String str2, String str3, String str4, String str5, String str6, RFQ3AA8 rfq3aa8, String str7, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, rfq3aa8, str7, (i10 & 256) != 0 ? false : z10);
    }
}
