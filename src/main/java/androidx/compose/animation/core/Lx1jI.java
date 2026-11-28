package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements QwG7ExJ {
    public boolean fdmP9GD;
    public Gyx10a gmzPK;
    public final Wg91SLQ njNibPNp;
    public final androidx.compose.runtime.FjjWA4N vo5p9AUA;
    public long xINpNt2d;
    public long zYD7SXW6;

    public Lx1jI(Wg91SLQ wg91SLQ, Object obj, Gyx10a gyx10a, long j10, long j11, boolean z10) {
        Gyx10a gyx10aIvfTYNl;
        this.njNibPNp = wg91SLQ;
        this.vo5p9AUA = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.gmzPK = (gyx10a == null || (gyx10aIvfTYNl = NUIvmoc.ivfTYNl(gyx10a)) == null) ? Bv3FS.rjljd6i(wg91SLQ, obj) : gyx10aIvfTYNl;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = j11;
        this.fdmP9GD = z10;
    }

    public final void ceTXybVl(boolean z10) {
        this.fdmP9GD = z10;
    }

    public void d3penA(Object obj) {
        this.vo5p9AUA.setValue(obj);
    }

    public final void egsKh(long j10) {
        this.zYD7SXW6 = j10;
    }

    public final void f4bPf(Gyx10a gyx10a) {
        this.gmzPK = gyx10a;
    }

    public final boolean fk0tr() {
        return this.fdmP9GD;
    }

    public final Gyx10a gA0EO() {
        return this.gmzPK;
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    public Object getValue() {
        return this.vo5p9AUA.getValue();
    }

    public final Object jdF33N() {
        return this.njNibPNp.aXYSYCVY().invoke(this.gmzPK);
    }

    public final long q1ORKN() {
        return this.xINpNt2d;
    }

    public final Wg91SLQ sMxPLer() {
        return this.njNibPNp;
    }

    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + jdF33N() + ", isRunning=" + this.fdmP9GD + ", lastFrameTimeNanos=" + this.zYD7SXW6 + ", finishedTimeNanos=" + this.xINpNt2d + ')';
    }

    public final long yxejkub() {
        return this.zYD7SXW6;
    }

    public final void z3luKc(long j10) {
        this.xINpNt2d = j10;
    }

    public /* synthetic */ Lx1jI(Wg91SLQ wg91SLQ, Object obj, Gyx10a gyx10a, long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(wg91SLQ, obj, (i10 & 4) != 0 ? null : gyx10a, (i10 & 8) != 0 ? Long.MIN_VALUE : j10, (i10 & 16) != 0 ? Long.MIN_VALUE : j11, (i10 & 32) != 0 ? false : z10);
    }
}
