package com.paytmbank.walletnew;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SGWnGZ {
    public String aXYSYCVY;
    public String dUI84;
    public String eLbhX59K;
    public Integer eszJ2B0a;
    public String ivfTYNl;
    public long oZ7qYn;
    public String osx7Pl0E;
    public long rjljd6i;
    public String zDWsfFRp;
    public int zPJpxWz;

    public SGWnGZ(Integer num, String requestType, String requestUrl, String str, String str2, String str3, String response, long j10, long j11, int i10) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(requestUrl, "requestUrl");
        Intrinsics.checkNotNullParameter(response, "response");
        this.eszJ2B0a = num;
        this.aXYSYCVY = requestType;
        this.eLbhX59K = requestUrl;
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = response;
        this.oZ7qYn = j10;
        this.rjljd6i = j11;
        this.zPJpxWz = i10;
    }

    public final String aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String dUI84() {
        return this.zDWsfFRp;
    }

    public final int eLbhX59K() {
        return this.zPJpxWz;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGWnGZ)) {
            return false;
        }
        SGWnGZ sGWnGZ = (SGWnGZ) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sGWnGZ.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sGWnGZ.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, sGWnGZ.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, sGWnGZ.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, sGWnGZ.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, sGWnGZ.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, sGWnGZ.dUI84) && this.oZ7qYn == sGWnGZ.oZ7qYn && this.rjljd6i == sGWnGZ.rjljd6i && this.zPJpxWz == sGWnGZ.zPJpxWz;
    }

    public final String eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        Integer num = this.eszJ2B0a;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        String str = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.osx7Pl0E;
        return ((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.dUI84.hashCode()) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + Integer.hashCode(this.zPJpxWz);
    }

    public final long ivfTYNl() {
        return this.oZ7qYn;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final long osx7Pl0E() {
        return this.rjljd6i;
    }

    public final String rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "PassbookCache(id=" + this.eszJ2B0a + ", requestType=" + this.aXYSYCVY + ", requestUrl=" + this.eLbhX59K + ", queryParams=" + this.zDWsfFRp + ", header=" + this.ivfTYNl + ", bodyData=" + this.osx7Pl0E + ", response=" + this.dUI84 + ", lastRequestTime=" + this.oZ7qYn + ", maxAge=" + this.rjljd6i + ", hitCount=" + this.zPJpxWz + ")";
    }

    public final Integer zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public final String zPJpxWz() {
        return this.dUI84;
    }
}
