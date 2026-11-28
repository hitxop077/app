package net.one97.paytm.moneytransfer.eas.helper;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public AAnYcst(String str, String str2, String accountType, String str3) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.eLbhX59K = accountType;
        this.zDWsfFRp = str3;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str3 = this.zDWsfFRp;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CheckBalanceData(totalBalance=" + this.eszJ2B0a + ", availableBalance=" + this.aXYSYCVY + ", accountType=" + this.eLbhX59K + ", instrumentId=" + this.zDWsfFRp + ")";
    }
}
