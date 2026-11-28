package p653vc;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final boolean aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final Drawable zDWsfFRp;

    public Lx1jI(String str, boolean z10, String str2, Drawable drawable, String str3, String str4, String str5, String str6, String str7) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = str2;
        this.zDWsfFRp = drawable;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = str6;
        this.rjljd6i = str7;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && this.aXYSYCVY == lx1jI.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lx1jI.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lx1jI.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lx1jI.dUI84) && Intrinsics.areEqual(this.oZ7qYn, lx1jI.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, lx1jI.rjljd6i);
    }

    public final Drawable eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Drawable drawable = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.oZ7qYn;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.rjljd6i;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.dUI84;
    }

    public final boolean oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.rjljd6i;
    }

    public String toString() {
        return "SanitizedLoyaltyModel(txnDateForHeader=" + this.eszJ2B0a + ", isOfferIconImageValid=" + this.aXYSYCVY + ", offerIconRequestUrl=" + this.eLbhX59K + ", offerIconDrawable=" + this.zDWsfFRp + ", tvAmount=" + this.ivfTYNl + ", txnAccountingAmount=" + this.osx7Pl0E + ", tvReceiveType=" + this.dUI84 + ", passbookClosingBalance=" + this.oZ7qYn + ", tvSendReceiveTime=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }
}
