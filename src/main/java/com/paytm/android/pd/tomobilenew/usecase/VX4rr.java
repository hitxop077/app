package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VX4rr {
    public final boolean aXYSYCVY;
    public final long eLbhX59K;
    public final boolean eszJ2B0a;
    public final Function0 ivfTYNl;
    public final B7egvu zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, DrXCNOo9.class, "suggestionPerfNowMs", "suggestionPerfNowMs()J", 1);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(DrXCNOo9.zDWsfFRp());
        }
    }

    public VX4rr(boolean z10, boolean z11, long j10, B7egvu sink, Function0 clock) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = sink;
        this.ivfTYNl = clock;
    }

    public final void aXYSYCVY(ZnYtB8l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.eszJ2B0a) {
            if (this.aXYSYCVY || event.rjljd6i()) {
                this.zDWsfFRp.eszJ2B0a(event);
            }
        }
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VX4rr)) {
            return false;
        }
        VX4rr vX4rr = (VX4rr) obj;
        return this.eszJ2B0a == vX4rr.eszJ2B0a && this.aXYSYCVY == vX4rr.aXYSYCVY && this.eLbhX59K == vX4rr.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, vX4rr.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, vX4rr.ivfTYNl);
    }

    public final long eszJ2B0a(long j10) {
        return RangesKt.coerceAtLeast(osx7Pl0E() - j10, 0L);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final long ivfTYNl() {
        return this.eLbhX59K;
    }

    public final long osx7Pl0E() {
        return ((Number) this.ivfTYNl.invoke()).longValue();
    }

    public String toString() {
        return "SuggestionPerfContext(enabled=" + this.eszJ2B0a + ", sampledIn=" + this.aXYSYCVY + ", screenOpenElapsedMs=" + this.eLbhX59K + ", sink=" + this.zDWsfFRp + ", clock=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ VX4rr(boolean z10, boolean z11, long j10, B7egvu b7egvu, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, j10, b7egvu, (i10 & 16) != 0 ? MY3jR.INSTANCE : function0);
    }
}
