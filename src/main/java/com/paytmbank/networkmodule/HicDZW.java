package com.paytmbank.networkmodule;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public final Long aXYSYCVY;
    public final Long eLbhX59K;
    public final String eszJ2B0a;

    public HicDZW(String str, Long l10, Long l11) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = l10;
        this.eLbhX59K = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, hicDZW.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, hicDZW.eLbhX59K);
    }

    public final int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.eLbhX59K;
        return iHashCode2 + (l11 != null ? l11.hashCode() : 0);
    }

    public final String toString() {
        return "PBNetworkDecompressionData(responseBody=" + this.eszJ2B0a + ", decompressionTime=" + this.aXYSYCVY + ", decompressedResponseSize=" + this.eLbhX59K + ")";
    }
}
