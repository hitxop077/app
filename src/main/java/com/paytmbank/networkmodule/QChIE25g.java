package com.paytmbank.networkmodule;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class QChIE25g {
    public Integer aXYSYCVY;
    public final Exception dUI84;
    public final byte[] eLbhX59K;
    public final int eszJ2B0a;
    public final ArrayList ivfTYNl;
    public final String oZ7qYn;
    public final LinkedHashMap osx7Pl0E;
    public final boolean rjljd6i;
    public final long zDWsfFRp;
    public final boolean zPJpxWz;

    public QChIE25g(int i10, Integer num, byte[] bArr, long j10, ArrayList arrayList, LinkedHashMap linkedHashMap, Exception exc, String str, boolean z10, boolean z11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = num;
        this.eLbhX59K = bArr;
        this.zDWsfFRp = j10;
        this.ivfTYNl = arrayList;
        this.osx7Pl0E = linkedHashMap;
        this.dUI84 = exc;
        this.oZ7qYn = str;
        this.rjljd6i = z10;
        this.zPJpxWz = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QChIE25g)) {
            return false;
        }
        QChIE25g qChIE25g = (QChIE25g) obj;
        return this.eszJ2B0a == qChIE25g.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, qChIE25g.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, qChIE25g.eLbhX59K) && this.zDWsfFRp == qChIE25g.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, qChIE25g.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, qChIE25g.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, qChIE25g.dUI84) && Intrinsics.areEqual(this.oZ7qYn, qChIE25g.oZ7qYn) && this.rjljd6i == qChIE25g.rjljd6i && this.zPJpxWz == qChIE25g.zPJpxWz;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        byte[] bArr = this.eLbhX59K;
        int iHashCode3 = (this.osx7Pl0E.hashCode() + ((this.ivfTYNl.hashCode() + ((Long.hashCode(this.zDWsfFRp) + ((Boolean.hashCode(false) + ((iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31)) * 31)) * 31)) * 31)) * 31;
        Exception exc = this.dUI84;
        int iHashCode4 = (iHashCode3 + (exc == null ? 0 : exc.hashCode())) * 31;
        String str = this.oZ7qYn;
        return Boolean.hashCode(this.zPJpxWz) + ((Boolean.hashCode(this.rjljd6i) + ((Boolean.hashCode(false) + ((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NetworkResponseData(finishedReason=" + this.eszJ2B0a + ", statusCode=" + this.aXYSYCVY + ", data=" + Arrays.toString(this.eLbhX59K) + ", notModified=false, networkTimeMs=" + this.zDWsfFRp + ", allHeaders=" + this.ivfTYNl + ", headers=" + this.osx7Pl0E + ", exception=" + this.dUI84 + ", protocol=" + this.oZ7qYn + ", isEncoded=false, wasCached=" + this.rjljd6i + ", isRequestSent=" + this.zPJpxWz + ")";
    }
}
