package com.paytm.android.pd.common.compose;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public final float aXYSYCVY;
    public final androidx.compose.foundation.lazy.PGzD6265 eLbhX59K;
    public final float eszJ2B0a;
    public final QwG7ExJ ivfTYNl;
    public final androidx.compose.ui.input.nestedscroll.MY3jR osx7Pl0E;
    public final FjjWA4N zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.input.nestedscroll.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.MY3jR
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
        public long mo96onPreScrollOzD1aCk(long j10, int i10) {
            float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
            if (fUYRSwDm > 0.0f && W7Cnq5.this.eLbhX59K()) {
                return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
            }
            float fDUI84 = W7Cnq5.this.dUI84();
            W7Cnq5 w7Cnq5 = W7Cnq5.this;
            w7Cnq5.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(RangesKt.coerceIn(fxz8mb.GU39Hcg.qLLw0g(w7Cnq5.dUI84() + fxz8mb.GU39Hcg.qLLw0g(fUYRSwDm)), W7Cnq5.this.zDWsfFRp(), W7Cnq5.this.ivfTYNl())));
            return fu36n3.GU39Hcg.eszJ2B0a(0.0f, fDUI84 - W7Cnq5.this.dUI84());
        }
    }

    public /* synthetic */ W7Cnq5(float f10, float f11, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, pGzD6265);
    }

    public static final boolean aXYSYCVY(W7Cnq5 w7Cnq5) {
        return w7Cnq5.eLbhX59K.rtsRj() > 0 || w7Cnq5.eLbhX59K.oyaOvpOs() > 0;
    }

    public final float dUI84() {
        return ((fxz8mb.GU39Hcg) this.zDWsfFRp.getValue()).rJCQt16();
    }

    public final boolean eLbhX59K() {
        return ((Boolean) this.ivfTYNl.getValue()).booleanValue();
    }

    public final float ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void oZ7qYn(float f10) {
        this.zDWsfFRp.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public final androidx.compose.ui.input.nestedscroll.MY3jR osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final float zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public W7Cnq5(float f10, float f11, androidx.compose.foundation.lazy.PGzD6265 lazyListState) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = lazyListState;
        this.zDWsfFRp = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(f10), null, 2, null);
        this.ivfTYNl = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.common.compose.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(W7Cnq5.aXYSYCVY(this.njNibPNp));
            }
        });
        this.osx7Pl0E = new MY3jR();
    }
}
