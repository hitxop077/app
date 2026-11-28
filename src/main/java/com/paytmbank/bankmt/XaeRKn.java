package com.paytmbank.bankmt;

import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XaeRKn {
    public AMCashWalletV2 aXYSYCVY;
    public BankMtGetUserDetailResponse eszJ2B0a;

    public XaeRKn(BankMtGetUserDetailResponse bankMtGetUserDetailResponse, AMCashWalletV2 aMCashWalletV2) {
        this.eszJ2B0a = bankMtGetUserDetailResponse;
        this.aXYSYCVY = aMCashWalletV2;
    }

    public final BankMtGetUserDetailResponse aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XaeRKn)) {
            return false;
        }
        XaeRKn xaeRKn = (XaeRKn) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xaeRKn.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xaeRKn.aXYSYCVY);
    }

    public final AMCashWalletV2 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        BankMtGetUserDetailResponse bankMtGetUserDetailResponse = this.eszJ2B0a;
        int iHashCode = (bankMtGetUserDetailResponse == null ? 0 : bankMtGetUserDetailResponse.hashCode()) * 31;
        AMCashWalletV2 aMCashWalletV2 = this.aXYSYCVY;
        return iHashCode + (aMCashWalletV2 != null ? aMCashWalletV2.hashCode() : 0);
    }

    public String toString() {
        return "BankMTLandingResponse(bankMtGetUserDetailResponse=" + this.eszJ2B0a + ", bankMtGetUserBalanceResponse=" + this.aXYSYCVY + ")";
    }
}
