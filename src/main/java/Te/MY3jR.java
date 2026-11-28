package Te;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final Boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String vpa, String str, String str2, String str3, String str4, String str5, Boolean bool) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        this.eszJ2B0a = vpa;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = str4;
        this.osx7Pl0E = str5;
        this.dUI84 = bool;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final Boolean dUI84() {
        return this.dUI84;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84);
    }

    public final String eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.dUI84;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "CacheModel(vpa=" + this.eszJ2B0a + ", name=" + this.aXYSYCVY + ", verifiedName=" + this.eLbhX59K + ", mid=" + this.zDWsfFRp + ", mcc=" + this.ivfTYNl + ", lastUpdated=" + this.osx7Pl0E + ", isVerifiedMerchant=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
