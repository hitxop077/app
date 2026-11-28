package net.one97.paytm.moneytransfer.eas.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class O5Z56VT6 {
    public String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final boolean rjljd6i;
    public final String zDWsfFRp;
    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd zPJpxWz;

    public O5Z56VT6(int i10, String name, String errorCode, String signStatus, String str, String str2, String str3, boolean z10, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(signStatus, "signStatus");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = name;
        this.eLbhX59K = errorCode;
        this.zDWsfFRp = signStatus;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
        this.oZ7qYn = z10;
        this.rjljd6i = z11;
        this.zPJpxWz = n1vNRFSd;
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd aXYSYCVY() {
        return this.zPJpxWz;
    }

    public final String eLbhX59K() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O5Z56VT6)) {
            return false;
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) obj;
        return this.eszJ2B0a == o5z56vt6.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, o5z56vt6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, o5z56vt6.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, o5z56vt6.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, o5z56vt6.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, o5z56vt6.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, o5z56vt6.dUI84) && this.oZ7qYn == o5z56vt6.oZ7qYn && this.rjljd6i == o5z56vt6.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, o5z56vt6.zPJpxWz);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31;
        String str = this.ivfTYNl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.osx7Pl0E;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dUI84;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + Boolean.hashCode(this.rjljd6i)) * 31;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.zPJpxWz;
        return iHashCode4 + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "UPIVpaVerifyModel(code=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", errorCode=" + this.eLbhX59K + ", signStatus=" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", custId=" + this.osx7Pl0E + ", mcc=" + this.dUI84 + ", viaCache=" + this.oZ7qYn + ", merchantVerified=" + this.rjljd6i + ", error=" + this.zPJpxWz + ")";
    }

    public final boolean zDWsfFRp() {
        return this.rjljd6i;
    }
}
