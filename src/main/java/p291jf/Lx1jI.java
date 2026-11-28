package p291jf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public Lx1jI(String str, String str2, String str3, String str4) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = str3;
        this.zDWsfFRp = str4;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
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
        return this.eLbhX59K;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zDWsfFRp;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentMetaInfo(title=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", cta=" + this.eLbhX59K + ", deeplink=" + this.zDWsfFRp + ")";
    }
}
