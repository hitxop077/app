package com.paytmbank.bankmt;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F {
    public String aXYSYCVY;
    public String eLbhX59K;
    public boolean eszJ2B0a;

    public U080F(boolean z10, String str, String str2) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return this.eszJ2B0a == u080f.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, u080f.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "TwoFaWalletRequestModel(twoFaRequired=" + this.eszJ2B0a + ", passCodeToken=" + this.aXYSYCVY + ", addMoneyTxnId=" + this.eLbhX59K + ")";
    }
}
