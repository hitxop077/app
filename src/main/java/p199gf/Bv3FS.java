package p199gf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Bv3FS {
    public final String aXYSYCVY;
    public final String dUI84;
    public final Integer eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public Integer oZ7qYn;
    public final String osx7Pl0E;
    public String rjljd6i;
    public final Integer zDWsfFRp;
    public Integer zPJpxWz;

    public Bv3FS(String str, String str2, Integer num, Integer num2, String str3, String str4, String str5, Integer num3, String str6, Integer num4) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = num;
        this.zDWsfFRp = num2;
        this.ivfTYNl = str3;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
        this.oZ7qYn = num3;
        this.rjljd6i = str6;
        this.zPJpxWz = num4;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final Integer eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, bv3FS.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, bv3FS.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, bv3FS.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, bv3FS.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, bv3FS.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, bv3FS.dUI84) && Intrinsics.areEqual(this.oZ7qYn, bv3FS.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, bv3FS.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, bv3FS.zPJpxWz);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dUI84;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num3 = this.oZ7qYn;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str6 = this.rjljd6i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.zPJpxWz;
        return iHashCode9 + (num4 != null ? num4.hashCode() : 0);
    }

    public final Integer ivfTYNl() {
        return this.oZ7qYn;
    }

    public final Integer oZ7qYn() {
        return this.zPJpxWz;
    }

    public final String osx7Pl0E() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "MTHawkEyeEvent(customMessage=" + this.eszJ2B0a + ", customMessage1=" + this.aXYSYCVY + ", customValue=" + this.eLbhX59K + ", customValue1=" + this.zDWsfFRp + ", screenName=" + this.ivfTYNl + ", flow=" + this.osx7Pl0E + ", verticalId=" + this.dUI84 + ", errorCode=" + this.oZ7qYn + ", errorMsg=" + this.rjljd6i + ", responseTime=" + this.zPJpxWz + ")";
    }

    public final Integer zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final String zPJpxWz() {
        return this.dUI84;
    }
}
