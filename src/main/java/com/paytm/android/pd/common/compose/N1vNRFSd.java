package com.paytm.android.pd.common.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final W7Cnq5 eszJ2B0a;

    public /* synthetic */ N1vNRFSd(W7Cnq5 w7Cnq5, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, f10, f11);
    }

    public final float aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Float.compare(this.eLbhX59K, n1vNRFSd.eLbhX59K) == 0;
    }

    public final W7Cnq5 eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "CollapsingHeaderResult(state=" + this.eszJ2B0a + ", animatedHeight=" + fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY) + ", progress=" + this.eLbhX59K + ")";
    }

    public N1vNRFSd(W7Cnq5 state, float f10, float f11) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = state;
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
    }
}
