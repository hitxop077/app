package p020ah;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public final double aXYSYCVY;
    public final Double dUI84;
    public final Double eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean osx7Pl0E;
    public final String zDWsfFRp;

    public RFQ3AA8(String title, double d10, Double d11, String str, boolean z10, boolean z11, Double d12) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = title;
        this.aXYSYCVY = d10;
        this.eLbhX59K = d11;
        this.zDWsfFRp = str;
        this.ivfTYNl = z10;
        this.osx7Pl0E = z11;
        this.dUI84 = d12;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean dUI84() {
        return this.ivfTYNl;
    }

    public final Double eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Double.compare(this.aXYSYCVY, rfq3aa8.aXYSYCVY) == 0 && Intrinsics.areEqual((Object) this.eLbhX59K, (Object) rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && this.ivfTYNl == rfq3aa8.ivfTYNl && this.osx7Pl0E == rfq3aa8.osx7Pl0E && Intrinsics.areEqual((Object) this.dUI84, (Object) rfq3aa8.dUI84);
    }

    public final Double eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Double.hashCode(this.aXYSYCVY)) * 31;
        Double d10 = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.zDWsfFRp;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31;
        Double d11 = this.dUI84;
        return iHashCode3 + (d11 != null ? d11.hashCode() : 0);
    }

    public final double ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "TagDetailCardData(title=" + this.eszJ2B0a + ", totalAmount=" + this.aXYSYCVY + ", receivedAmount=" + this.eLbhX59K + ", emoji=" + this.zDWsfFRp + ", isSpendTotal=" + this.ivfTYNl + ", isReceivedTotal=" + this.osx7Pl0E + ", categoryBudgetAmount=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
