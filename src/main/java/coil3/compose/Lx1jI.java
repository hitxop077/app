package coil3.compose;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.CPitRVD;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends androidx.compose.ui.graphics.painter.LNd998w {
    public final AjKBk bBHqyf;
    public boolean cOkM2;
    public final boolean ca3iT;
    public final long dNE3s;
    public final TimeSource i2VlO;
    public androidx.compose.ui.graphics.painter.LNd998w lw3QOa;
    public final androidx.compose.ui.layout.Lx1jI pz7TsV;
    public float sRtu3PUY;
    public final androidx.compose.ui.graphics.painter.LNd998w vskcqLTQ;
    public TimeMark xnFvJEz;
    public CpUzy ytgMq;
    public final boolean zigsCJW;

    public /* synthetic */ Lx1jI(androidx.compose.ui.graphics.painter.LNd998w lNd998w, androidx.compose.ui.graphics.painter.LNd998w lNd998w2, androidx.compose.ui.layout.Lx1jI lx1jI, long j10, TimeSource timeSource, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, lNd998w2, lx1jI, j10, timeSource, z10, z11);
    }

    private final long q1ORKN() {
        androidx.compose.ui.graphics.painter.LNd998w lNd998w = this.lw3QOa;
        long jOZ7qYn = lNd998w != null ? lNd998w.oZ7qYn() : fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        androidx.compose.ui.graphics.painter.LNd998w lNd998w2 = this.vskcqLTQ;
        long jOZ7qYn2 = lNd998w2 != null ? lNd998w2.oZ7qYn() : fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        boolean z10 = jOZ7qYn != 9205357640488583168L;
        boolean z11 = jOZ7qYn2 != 9205357640488583168L;
        if (z10 && z11) {
            return fu36n3.VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jOZ7qYn >> 32)), Float.intBitsToFloat((int) (jOZ7qYn2 >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jOZ7qYn & 4294967295L)), Float.intBitsToFloat((int) (jOZ7qYn2 & 4294967295L))))) & 4294967295L));
        }
        if (this.ca3iT) {
            if (z10) {
                return jOZ7qYn;
            }
            if (z11) {
                return jOZ7qYn2;
            }
        }
        return fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }

    private final long qLLw0g(long j10, long j11) {
        return (j10 == 9205357640488583168L || fu36n3.VVpVRy.qLLw0g(j10) || j11 == 9205357640488583168L || fu36n3.VVpVRy.qLLw0g(j11)) ? j11 : CPitRVD.aXYSYCVY(j10, this.pz7TsV.eszJ2B0a(j10, j11));
    }

    private final void uTIfLNK0(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, androidx.compose.ui.graphics.painter.LNd998w lNd998w, float f10) {
        if (lNd998w == null || f10 <= 0.0f) {
            return;
        }
        long jEszJ2B0a = xbU7b.eszJ2B0a();
        long jQLLw0g = qLLw0g(lNd998w.oZ7qYn(), jEszJ2B0a);
        if (jEszJ2B0a == 9205357640488583168L || fu36n3.VVpVRy.qLLw0g(jEszJ2B0a)) {
            lNd998w.dUI84(xbU7b, jQLLw0g, f10, this.ytgMq);
            return;
        }
        float f11 = 2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jEszJ2B0a >> 32)) - Float.intBitsToFloat((int) (jQLLw0g >> 32))) / f11;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jEszJ2B0a & 4294967295L)) - Float.intBitsToFloat((int) (jQLLw0g & 4294967295L))) / f11;
        xbU7b.oG3PNj().dUI84().oZ7qYn(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            lNd998w.dUI84(xbU7b, jQLLw0g, f10, this.ytgMq);
        } finally {
            float f12 = -fIntBitsToFloat;
            float f13 = -fIntBitsToFloat2;
            xbU7b.oG3PNj().dUI84().oZ7qYn(f12, f13, f12, f13);
        }
    }

    private final int uYRSwDm() {
        return this.bBHqyf.zDWsfFRp();
    }

    private final void yxejkub(int i10) {
        this.bBHqyf.dUI84(i10);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.ytgMq = cpUzy;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.sRtu3PUY = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        return q1ORKN();
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        if (this.cOkM2) {
            uTIfLNK0(xbU7b, this.vskcqLTQ, this.sRtu3PUY);
            return;
        }
        TimeMark timeMarkMarkNow = this.xnFvJEz;
        if (timeMarkMarkNow == null) {
            timeMarkMarkNow = this.i2VlO.markNow();
            this.xnFvJEz = timeMarkMarkNow;
        }
        float fM1820getInWholeMillisecondsimpl = Duration.m1820getInWholeMillisecondsimpl(timeMarkMarkNow.mo1799elapsedNowUwyO8pc()) / Duration.m1820getInWholeMillisecondsimpl(this.dNE3s);
        float fCoerceIn = RangesKt.coerceIn(fM1820getInWholeMillisecondsimpl, 0.0f, 1.0f);
        float f10 = this.sRtu3PUY;
        float f11 = fCoerceIn * f10;
        if (this.zigsCJW) {
            f10 -= f11;
        }
        this.cOkM2 = fM1820getInWholeMillisecondsimpl >= 1.0f;
        uTIfLNK0(xbU7b, this.lw3QOa, f10);
        uTIfLNK0(xbU7b, this.vskcqLTQ, f11);
        if (this.cOkM2) {
            this.lw3QOa = null;
        } else {
            yxejkub(uYRSwDm() + 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Lx1jI(androidx.compose.ui.graphics.painter.LNd998w lNd998w, androidx.compose.ui.graphics.painter.LNd998w lNd998w2, androidx.compose.ui.layout.Lx1jI lx1jI, long j10, TimeSource timeSource, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long duration;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = (i10 & 4) != 0 ? androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        if ((i10 & 8) != 0) {
            Duration.Companion companion = Duration.INSTANCE;
            duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        } else {
            duration = j10;
        }
        this(lNd998w, lNd998w2, lx1jIIvfTYNl, duration, (i10 & 16) != 0 ? TimeSource.Monotonic.INSTANCE : timeSource, (i10 & 32) != 0 ? true : z10, (i10 & 64) != 0 ? false : z11, null);
    }

    public Lx1jI(androidx.compose.ui.graphics.painter.LNd998w lNd998w, androidx.compose.ui.graphics.painter.LNd998w lNd998w2, androidx.compose.ui.layout.Lx1jI lx1jI, long j10, TimeSource timeSource, boolean z10, boolean z11) {
        this.vskcqLTQ = lNd998w2;
        this.pz7TsV = lx1jI;
        this.dNE3s = j10;
        this.i2VlO = timeSource;
        this.zigsCJW = z10;
        this.ca3iT = z11;
        this.bBHqyf = ANdw3bYe.eszJ2B0a(0);
        this.sRtu3PUY = 1.0f;
        this.lw3QOa = lNd998w;
    }
}
