package Am;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public final Integer aXYSYCVY;
    public final int dUI84;
    public final String eLbhX59K;
    public final Boolean eszJ2B0a;
    public final Boolean ivfTYNl;
    public final String osx7Pl0E;
    public final Boolean zDWsfFRp;

    public N1vNRFSd(Boolean bool, Integer num, String str, Boolean bool2, Boolean bool3, String str2, int i10) {
        this.eszJ2B0a = bool;
        this.aXYSYCVY = num;
        this.eLbhX59K = str;
        this.zDWsfFRp = bool2;
        this.ivfTYNl = bool3;
        this.osx7Pl0E = str2;
        this.dUI84 = i10;
    }

    public final String aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final int eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, n1vNRFSd.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, n1vNRFSd.osx7Pl0E) && this.dUI84 == n1vNRFSd.dUI84;
    }

    public final Integer eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        Boolean bool = this.eszJ2B0a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.dUI84);
    }

    public final Boolean ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final Boolean osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ScanConfigData(isFromH5=" + this.eszJ2B0a + ", scannerType=" + this.aXYSYCVY + ", qrCodeId=" + this.eLbhX59K + ", isScanOnly=" + this.zDWsfFRp + ", isDeviceIdValidateOnly=" + this.ivfTYNl + ", source=" + this.osx7Pl0E + ", viewExperiment=" + this.dUI84 + ")";
    }

    public final Boolean zDWsfFRp() {
        return this.ivfTYNl;
    }
}
