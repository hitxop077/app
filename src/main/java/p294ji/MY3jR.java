package p294ji;

import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final Integer aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Integer ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public MY3jR(String str, Integer num, String str2, String str3, Integer num2, String str4, String str5) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = num;
        this.eLbhX59K = str2;
        this.zDWsfFRp = str3;
        this.ivfTYNl = num2;
        this.osx7Pl0E = str4;
        this.dUI84 = str5;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String dUI84() {
        return this.eszJ2B0a;
    }

    public final Integer eLbhX59K() {
        return this.aXYSYCVY;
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
        return this.zDWsfFRp;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.osx7Pl0E;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dUI84;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final Integer osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final String zDWsfFRp() {
        return this.dUI84;
    }

    public String toString() {
        return pdEt.kPFvAyVTaFL + this.eszJ2B0a + ", apiTxnStatusKey=" + this.aXYSYCVY + ", apiTxnSource=" + this.eLbhX59K + ", apiTxnErrorCode=" + this.zDWsfFRp + ", dbTxnStatusKey=" + this.ivfTYNl + ", dbTxnSource=" + this.osx7Pl0E + ", dbTxnErrorCode=" + this.dUI84 + ")";
    }
}
