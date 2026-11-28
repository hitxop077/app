package com.paytmbank.walletnew;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TeLT1 {
    public boolean aXYSYCVY;
    public String eLbhX59K;
    public String eszJ2B0a;
    public boolean ivfTYNl;
    public boolean zDWsfFRp;

    public TeLT1(String str, boolean z10, String str2, boolean z11, boolean z12) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = str2;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
    }

    public final void aXYSYCVY(String str) {
        this.eLbhX59K = str;
    }

    public final void dUI84(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public final void eLbhX59K(boolean z10) {
        this.ivfTYNl = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeLT1)) {
            return false;
        }
        TeLT1 teLT1 = (TeLT1) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, teLT1.eszJ2B0a) && this.aXYSYCVY == teLT1.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, teLT1.eLbhX59K) && this.zDWsfFRp == teLT1.zDWsfFRp && this.ivfTYNl == teLT1.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31;
        String str2 = this.eLbhX59K;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final void ivfTYNl(String str) {
        this.eszJ2B0a = str;
    }

    public final boolean oZ7qYn() {
        return this.ivfTYNl;
    }

    public final void osx7Pl0E(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final boolean rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "P2B2FARequestModel(passCodeToken=" + this.eszJ2B0a + ", twoFaRequired=" + this.aXYSYCVY + ", addMoneyTxnId=" + this.eLbhX59K + ", isPassCodeExist=" + this.zDWsfFRp + ", is2FANeededForTxn=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ TeLT1(String str, boolean z10, String str2, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12);
    }
}
