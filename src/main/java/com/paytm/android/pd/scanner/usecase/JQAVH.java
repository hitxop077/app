package com.paytm.android.pd.scanner.usecase;

import android.view.Choreographer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH implements GU39Hcg {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public final Lazy eszJ2B0a;
    public final AAnYcst ivfTYNl;
    public Long zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Choreographer.FrameCallback {
        public AAnYcst() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            JQAVH.this.eLbhX59K++;
            if (JQAVH.this.aXYSYCVY) {
                JQAVH.this.rjljd6i().postFrameCallback(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JQAVH(final W3.LNd998w choreographerProvider) {
        Intrinsics.checkNotNullParameter(choreographerProvider, "choreographerProvider");
        this.eszJ2B0a = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.usecase.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.oZ7qYn(choreographerProvider);
            }
        });
        this.ivfTYNl = new AAnYcst();
    }

    public static final Choreographer oZ7qYn(W3.LNd998w lNd998w) {
        return lNd998w.get();
    }

    @Override // com.paytm.android.pd.scanner.usecase.GU39Hcg
    public void aXYSYCVY() {
        if (this.aXYSYCVY) {
            rjljd6i().removeFrameCallback(this.ivfTYNl);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.eLbhX59K = 0;
        this.aXYSYCVY = true;
        rjljd6i().postFrameCallback(this.ivfTYNl);
        this.zDWsfFRp = Long.valueOf(jCurrentTimeMillis);
    }

    @Override // com.paytm.android.pd.scanner.usecase.GU39Hcg
    public GU39Hcg.MY3jR eszJ2B0a() {
        Long l10 = this.zDWsfFRp;
        if (l10 == null) {
            return null;
        }
        long jLongValue = l10.longValue();
        this.zDWsfFRp = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        rjljd6i().removeFrameCallback(this.ivfTYNl);
        this.aXYSYCVY = false;
        long j10 = jCurrentTimeMillis - jLongValue;
        int i10 = this.eLbhX59K;
        this.eLbhX59K = 0;
        float f10 = j10 / 1000.0f;
        float f11 = f10 * 60;
        float f12 = i10;
        float f13 = f11 - f12;
        float f14 = 0.0f;
        float f15 = f11 > 0.0f ? (f13 / f11) * 100 : 0.0f;
        float f16 = f10 * 30;
        float f17 = f16 - f12;
        if (f16 > 0.0f) {
            f14 = 100 * (f17 / f16);
        }
        GU39Hcg.MY3jR mY3jR = new GU39Hcg.MY3jR(jLongValue, i10, j10, f11, f13, f15, f16, f17, f14);
        mY3jR.toString();
        return mY3jR;
    }

    public final Choreographer rjljd6i() {
        return (Choreographer) this.eszJ2B0a.getValue();
    }

    public /* synthetic */ JQAVH(W3.LNd998w lNd998w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new W3.N1vNRFSd() : lNd998w);
    }
}
