package net.one97.paytm.phoenix.error;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final Integer aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String zDWsfFRp;

    public MY3jR(int i10, Integer num, String str, String str2) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = num;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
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
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zDWsfFRp;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PhoenixContainerErrorData(errorCode=" + this.eszJ2B0a + ", webViewErrorCode=" + this.aXYSYCVY + ", webViewErrorDescription=" + this.eLbhX59K + ", errorOccurredOnUrl=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ MY3jR(int i10, Integer num, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2);
    }
}
