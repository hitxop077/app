package com.paytm.android.chat.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZKBAd {
    public final int aXYSYCVY;
    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;

    public ZKBAd(kotlinx.coroutines.flow.HicDZW pagingData, int i10) {
        Intrinsics.checkNotNullParameter(pagingData, "pagingData");
        this.eszJ2B0a = pagingData;
        this.aXYSYCVY = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZKBAd)) {
            return false;
        }
        ZKBAd zKBAd = (ZKBAd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, zKBAd.eszJ2B0a) && this.aXYSYCVY == zKBAd.aXYSYCVY;
    }

    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "PagingDataHolder(pagingData=" + this.eszJ2B0a + ", position=" + this.aXYSYCVY + ")";
    }
}
