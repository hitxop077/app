package net.one97.paytm.passbook.caching.db.upiSearchSuggestions;

import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements Xg.RFQ3AA8 {
    public long aXYSYCVY;
    public boolean eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public String osx7Pl0E;
    public String zDWsfFRp;

    public MY3jR(String searchQuery, long j10, boolean z10, String str, String upiIdentifier, String str2) {
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(upiIdentifier, "upiIdentifier");
        this.eszJ2B0a = searchQuery;
        this.aXYSYCVY = j10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = str;
        this.ivfTYNl = upiIdentifier;
        this.osx7Pl0E = str2;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean dUI84() {
        return this.eLbhX59K;
    }

    public final long eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E);
    }

    @Override // Xg.RFQ3AA8
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31;
        String str2 = this.osx7Pl0E;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "UPISearchSuggestionsCache(searchQuery=" + this.eszJ2B0a + ", searchDate=" + this.aXYSYCVY + ", isFromAutoComplete=" + this.eLbhX59K + ", phoneNumber=" + this.zDWsfFRp + YXAkFhvmrjl.MtxHFYjGSJO + this.ivfTYNl + ", searchFields=" + this.osx7Pl0E + ")";
    }
}
