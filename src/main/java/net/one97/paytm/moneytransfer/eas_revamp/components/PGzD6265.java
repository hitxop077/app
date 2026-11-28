package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class PGzD6265 {
    public final int aXYSYCVY;
    public final float eLbhX59K;
    public final long eszJ2B0a;

    public /* synthetic */ PGzD6265(long j10, int i10, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, i10, f10);
    }

    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return fxz8mb.Jg4Z0Io9.ivfTYNl(this.eszJ2B0a, pGzD6265.eszJ2B0a) && this.aXYSYCVY == pGzD6265.aXYSYCVY && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, pGzD6265.eLbhX59K);
    }

    public final float eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((fxz8mb.Jg4Z0Io9.rjljd6i(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K);
    }

    public String toString() {
        return "AmountFieldStyle(fontSize=" + fxz8mb.Jg4Z0Io9.zPJpxWz(this.eszJ2B0a) + ", fontWeight=" + this.aXYSYCVY + ", currencyTopPadding=" + fxz8mb.GU39Hcg.yxejkub(this.eLbhX59K) + ")";
    }

    public PGzD6265(long j10, int i10, float f10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = f10;
    }
}
