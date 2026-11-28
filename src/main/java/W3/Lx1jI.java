package W3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public Lx1jI(String borderAnimBit, String qrBurstAnimBit, String boundaryAnimBit, String paytmQrBit) {
        Intrinsics.checkNotNullParameter(borderAnimBit, "borderAnimBit");
        Intrinsics.checkNotNullParameter(qrBurstAnimBit, "qrBurstAnimBit");
        Intrinsics.checkNotNullParameter(boundaryAnimBit, "boundaryAnimBit");
        Intrinsics.checkNotNullParameter(paytmQrBit, "paytmQrBit");
        this.eszJ2B0a = borderAnimBit;
        this.aXYSYCVY = qrBurstAnimBit;
        this.eLbhX59K = boundaryAnimBit;
        this.zDWsfFRp = paytmQrBit;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lx1jI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "ScannerAnimationBitData(borderAnimBit=" + this.eszJ2B0a + ", qrBurstAnimBit=" + this.aXYSYCVY + ", boundaryAnimBit=" + this.eLbhX59K + ", paytmQrBit=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
