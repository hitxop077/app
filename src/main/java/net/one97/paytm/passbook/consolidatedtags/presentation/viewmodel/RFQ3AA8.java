package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final Double eLbhX59K;
    public final String eszJ2B0a;
    public final LNd998w.MY3jR ivfTYNl;
    public final boolean zDWsfFRp;

    public RFQ3AA8(String tagName, int i10, Double d10, boolean z10, LNd998w.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.eszJ2B0a = tagName;
        this.aXYSYCVY = i10;
        this.eLbhX59K = d10;
        this.zDWsfFRp = z10;
        this.ivfTYNl = mY3jR;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final Double eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual((Object) this.eLbhX59K, (Object) rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, rfq3aa8.ivfTYNl);
    }

    public final LNd998w.MY3jR eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31;
        Double d10 = this.eLbhX59K;
        int iHashCode2 = (((iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31;
        LNd998w.MY3jR mY3jR = this.ivfTYNl;
        return iHashCode2 + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "TagData(tagName=" + this.eszJ2B0a + ", totalCount=" + this.aXYSYCVY + ", totalAmount=" + this.eLbhX59K + ", isPositiveReceived=" + this.zDWsfFRp + ", error=" + this.ivfTYNl + ")";
    }

    public final int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ RFQ3AA8(String str, int i10, Double d10, boolean z10, LNd998w.MY3jR mY3jR, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, d10, z10, (i11 & 16) != 0 ? null : mY3jR);
    }
}
