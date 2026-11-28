package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public final Object aXYSYCVY;
    public long dUI84;
    public final long eLbhX59K;
    public final Wg91SLQ eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N ivfTYNl;
    public long oZ7qYn = Long.MIN_VALUE;
    public Gyx10a osx7Pl0E;
    public final androidx.compose.runtime.FjjWA4N rjljd6i;
    public final Function0 zDWsfFRp;

    public GU39Hcg(Object obj, Wg91SLQ wg91SLQ, Gyx10a gyx10a, long j10, Object obj2, long j11, boolean z10, Function0 function0) {
        this.eszJ2B0a = wg91SLQ;
        this.aXYSYCVY = obj2;
        this.eLbhX59K = j11;
        this.zDWsfFRp = function0;
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.osx7Pl0E = NUIvmoc.ivfTYNl(gyx10a);
        this.dUI84 = j10;
        this.rjljd6i = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
    }

    public final long aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final Gyx10a dUI84() {
        return this.osx7Pl0E;
    }

    public final long eLbhX59K() {
        return this.dUI84;
    }

    public final void eszJ2B0a() {
        qLLw0g(false);
        this.zDWsfFRp.invoke();
    }

    public final Object ivfTYNl() {
        return this.ivfTYNl.getValue();
    }

    public final boolean oZ7qYn() {
        return ((Boolean) this.rjljd6i.getValue()).booleanValue();
    }

    public final Object osx7Pl0E() {
        return this.eszJ2B0a.aXYSYCVY().invoke(this.osx7Pl0E);
    }

    public final void q1ORKN(Object obj) {
        this.ivfTYNl.setValue(obj);
    }

    public final void qLLw0g(boolean z10) {
        this.rjljd6i.setValue(Boolean.valueOf(z10));
    }

    public final void rjljd6i(long j10) {
        this.oZ7qYn = j10;
    }

    public final void uTIfLNK0(Gyx10a gyx10a) {
        this.osx7Pl0E = gyx10a;
    }

    public final long zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final void zPJpxWz(long j10) {
        this.dUI84 = j10;
    }
}
