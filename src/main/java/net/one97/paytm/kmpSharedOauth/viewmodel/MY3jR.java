package net.one97.paytm.kmpSharedOauth.viewmodel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;

    public MY3jR(boolean z10, String str, String str2) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
    }

    public static /* synthetic */ MY3jR aXYSYCVY(MY3jR mY3jR, boolean z10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mY3jR.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            str = mY3jR.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            str2 = mY3jR.eLbhX59K;
        }
        return mY3jR.eszJ2B0a(z10, str, str2);
    }

    public final String eLbhX59K() {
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
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public final MY3jR eszJ2B0a(boolean z10, String str, String str2) {
        return new MY3jR(z10, str, str2);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ConnectEmailUiState(isLoading=" + this.eszJ2B0a + ", error=" + this.aXYSYCVY + ", authCode=" + this.eLbhX59K + ")";
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ MY3jR(boolean z10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }
}
