package net.one97.paytm.passbook.tags.v3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;

    public LNd998w(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY && this.eLbhX59K == lNd998w.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "TagRules(minSearchQueryLength=" + this.eszJ2B0a + ", minCreateTagLength=" + this.aXYSYCVY + ", maxTagLength=" + this.eLbhX59K + ")";
    }

    public /* synthetic */ LNd998w(int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 1 : i10, (i13 & 2) != 0 ? 3 : i11, (i13 & 4) != 0 ? 30 : i12);
    }
}
