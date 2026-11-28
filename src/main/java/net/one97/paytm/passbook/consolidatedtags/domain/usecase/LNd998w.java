package net.one97.paytm.passbook.consolidatedtags.domain.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final RFQ3AA8 zDWsfFRp;

    public LNd998w(String title, int i10, int i11, RFQ3AA8 kind, int i12) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.eszJ2B0a = title;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = kind;
        this.ivfTYNl = i12;
    }

    public final int aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final RFQ3AA8 eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY && this.eLbhX59K == lNd998w.eLbhX59K && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + Integer.hashCode(this.ivfTYNl);
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "SpendLegendRow(title=" + this.eszJ2B0a + ", amount=" + this.aXYSYCVY + ", position=" + this.eLbhX59K + ", kind=" + this.zDWsfFRp + ", count=" + this.ivfTYNl + ")";
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
