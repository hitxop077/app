package net.one97.paytm.network;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public final Map aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;

    public RFQ3AA8(String id2, Map data, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = data;
        this.eLbhX59K = j10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K;
    }

    public final Map eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Long.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "DataToUpdate(id=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", ttl=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ RFQ3AA8(String str, Map map, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, (i10 & 4) != 0 ? ZQB7k.eszJ2B0a.ivfTYNl() + 10000 : j10);
    }
}
