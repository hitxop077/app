package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.CpUzy;
import fxz8mb.AXWzg4r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a extends androidx.compose.ui.graphics.painter.LNd998w {
    public static final int xnFvJEz = 8;
    public int bBHqyf;
    public CpUzy ca3iT;
    public final VVpVRy dNE3s;
    public final AjKBk i2VlO;
    public float zigsCJW;
    public final FjjWA4N vskcqLTQ = AWBQ0Hz.ivfTYNl(fu36n3.VVpVRy.eLbhX59K(fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY()), null, 2, null);
    public final FjjWA4N pz7TsV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m203invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m203invoke() {
            if (Gyx10a.this.bBHqyf == Gyx10a.this.yxejkub()) {
                Gyx10a gyx10a = Gyx10a.this;
                gyx10a.rtsRj(gyx10a.yxejkub() + 1);
            }
        }
    }

    public Gyx10a(RFQ3AA8 rfq3aa8) {
        VVpVRy vVpVRy = new VVpVRy(rfq3aa8);
        vVpVRy.yxejkub(new MY3jR());
        this.dNE3s = vVpVRy;
        this.i2VlO = ANdw3bYe.eszJ2B0a(0);
        this.zigsCJW = 1.0f;
        this.bBHqyf = -1;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.ca3iT = cpUzy;
        return true;
    }

    public final void bsO5Vo(long j10) {
        this.dNE3s.rJCQt16(j10);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.zigsCJW = f10;
        return true;
    }

    public final void jAM6dcNA(CpUzy cpUzy) {
        this.dNE3s.uYRSwDm(cpUzy);
    }

    public final long mTWLV() {
        return ((fu36n3.VVpVRy) this.vskcqLTQ.getValue()).uTIfLNK0();
    }

    public final void n84TFkA9(long j10) {
        this.vskcqLTQ.setValue(fu36n3.VVpVRy.eLbhX59K(j10));
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        return mTWLV();
    }

    public final void oyaOvpOs(String str) {
        this.dNE3s.mTWLV(str);
    }

    public final void rJCQt16(boolean z10) {
        this.pz7TsV.setValue(Boolean.valueOf(z10));
    }

    public final void rtsRj(int i10) {
        this.i2VlO.dUI84(i10);
    }

    public final boolean uYRSwDm() {
        return ((Boolean) this.pz7TsV.getValue()).booleanValue();
    }

    public final int yxejkub() {
        return this.i2VlO.zDWsfFRp();
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        VVpVRy vVpVRy = this.dNE3s;
        CpUzy cpUzyQLLw0g = this.ca3iT;
        if (cpUzyQLLw0g == null) {
            cpUzyQLLw0g = vVpVRy.qLLw0g();
        }
        if (uYRSwDm() && xbU7b.getLayoutDirection() == AXWzg4r.Rtl) {
            long jGGesuy64 = xbU7b.gGesuy64();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
            long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
            lNd998wOG3PNj.zDWsfFRp().c1pvtY();
            try {
                lNd998wOG3PNj.dUI84().osx7Pl0E(-1.0f, 1.0f, jGGesuy64);
                vVpVRy.rjljd6i(xbU7b, this.zigsCJW, cpUzyQLLw0g);
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
            } catch (Throwable th2) {
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
                throw th2;
            }
        } else {
            vVpVRy.rjljd6i(xbU7b, this.zigsCJW, cpUzyQLLw0g);
        }
        this.bBHqyf = yxejkub();
    }
}
