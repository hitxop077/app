package S1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public int eszJ2B0a;
    public String ivfTYNl;
    public N1vNRFSd oZ7qYn;
    public Integer osx7Pl0E;
    public Integer zDWsfFRp;

    public MY3jR(int i10, String str, String str2, Integer num, String str3, Integer num2, String str4, N1vNRFSd displayMetadata) {
        Intrinsics.checkNotNullParameter(displayMetadata, "displayMetadata");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = num;
        this.ivfTYNl = str3;
        this.osx7Pl0E = num2;
        this.dUI84 = str4;
        this.oZ7qYn = displayMetadata;
    }

    public final String aXYSYCVY() {
        return this.dUI84;
    }

    public final Integer dUI84() {
        return this.osx7Pl0E;
    }

    public final N1vNRFSd eLbhX59K() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.dUI84;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.oZ7qYn.hashCode();
    }

    public final Integer ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public String toString() {
        return "AdEntity(id=" + this.eszJ2B0a + ", adRequestId=" + this.aXYSYCVY + ", adId=" + this.eLbhX59K + ", listPosition=" + this.zDWsfFRp + ", screenName=" + this.ivfTYNl + ", viewId=" + this.osx7Pl0E + ", adsSelectionId=" + this.dUI84 + ", displayMetadata=" + this.oZ7qYn + ")";
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
