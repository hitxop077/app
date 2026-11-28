package net.one97.paytm.passbook.caching.db.searchSuggestions;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements Xg.RFQ3AA8 {
    public long aXYSYCVY;
    public boolean eLbhX59K;
    public String eszJ2B0a;
    public String ivfTYNl;
    public String zDWsfFRp;

    public AAnYcst(String searchQuery, long j10, boolean z10, String str, String str2) {
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        this.eszJ2B0a = searchQuery;
        this.aXYSYCVY = j10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl);
    }

    @Override // Xg.RFQ3AA8
    public String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "SearchSuggestionsCache(searchQuery=" + this.eszJ2B0a + ", searchDate=" + this.aXYSYCVY + ", isFromAutoComplete=" + this.eLbhX59K + ", phoneNumber=" + this.zDWsfFRp + ", searchFields=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }
}
