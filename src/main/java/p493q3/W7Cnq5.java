package p493q3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final String osx7Pl0E;
    public final String rjljd6i;
    public final String zDWsfFRp;

    public W7Cnq5(int i10, String name, String errorCode, String signStatus, String str, String str2, String str3, boolean z10, String verificationType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(signStatus, "signStatus");
        Intrinsics.checkNotNullParameter(verificationType, "verificationType");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = name;
        this.eLbhX59K = errorCode;
        this.zDWsfFRp = signStatus;
        this.ivfTYNl = str;
        this.osx7Pl0E = str2;
        this.dUI84 = str3;
        this.oZ7qYn = z10;
        this.rjljd6i = verificationType;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, w7Cnq5.dUI84) && this.oZ7qYn == w7Cnq5.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, w7Cnq5.rjljd6i);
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
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31) + this.rjljd6i.hashCode();
    }

    public String toString() {
        return "UPIVpaVerifyModel(code=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", errorCode=" + this.eLbhX59K + ", signStatus=" + this.zDWsfFRp + ", type=" + this.ivfTYNl + ", custId=" + this.osx7Pl0E + ", mcc=" + this.dUI84 + ", viaCache=" + this.oZ7qYn + ", verificationType=" + this.rjljd6i + ")";
    }

    public final String zDWsfFRp() {
        return this.rjljd6i;
    }
}
