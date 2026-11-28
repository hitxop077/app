package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public final Function0 aXYSYCVY;
    public final boolean eLbhX59K;
    public final Function0 eszJ2B0a;

    public GU39Hcg(Function0 function0, Function0 function1, boolean z10) {
        this.eszJ2B0a = function0;
        this.aXYSYCVY = function1;
        this.eLbhX59K = z10;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Function0 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final Function0 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.eszJ2B0a.invoke()).floatValue() + ", maxValue=" + ((Number) this.aXYSYCVY.invoke()).floatValue() + ", reverseScrolling=" + this.eLbhX59K + ')';
    }
}
