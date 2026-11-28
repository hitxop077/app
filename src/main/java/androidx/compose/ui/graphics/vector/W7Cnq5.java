package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AL02fFI;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.VX4rr;
import androidx.compose.ui.graphics.WK4bFH;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends Bv3FS {
    public String aXYSYCVY;
    public final Lazy bsO5Vo;
    public float dUI84;
    public BcXKTU eLbhX59K;
    public List ivfTYNl;
    public boolean jAM6dcNA;
    public boolean mTWLV;
    public FjpcyPCD n84TFkA9;
    public float oZ7qYn;
    public int osx7Pl0E;
    public final FjpcyPCD oyaOvpOs;
    public float q1ORKN;
    public int qLLw0g;
    public boolean rJCQt16;
    public BcXKTU rjljd6i;
    public androidx.compose.ui.graphics.drawscope.Lx1jI rtsRj;
    public float uTIfLNK0;
    public float uYRSwDm;
    public float yxejkub;
    public float zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final WK4bFH invoke() {
            return AL02fFI.eszJ2B0a();
        }
    }

    public W7Cnq5() {
        super(null);
        this.aXYSYCVY = "";
        this.zDWsfFRp = 1.0f;
        this.ivfTYNl = U080F.ivfTYNl();
        this.osx7Pl0E = U080F.aXYSYCVY();
        this.dUI84 = 1.0f;
        this.zPJpxWz = U080F.eLbhX59K();
        this.qLLw0g = U080F.zDWsfFRp();
        this.q1ORKN = 4.0f;
        this.uYRSwDm = 1.0f;
        this.mTWLV = true;
        this.rJCQt16 = true;
        FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
        this.oyaOvpOs = fjpcyPCDEszJ2B0a;
        this.n84TFkA9 = fjpcyPCDEszJ2B0a;
        this.bsO5Vo = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) MY3jR.INSTANCE);
    }

    public final void bsO5Vo() {
        Lx1jI.eLbhX59K(this.ivfTYNl, this.oyaOvpOs);
        sMxPLer();
    }

    public final BcXKTU dUI84() {
        return this.rjljd6i;
    }

    @Override // androidx.compose.ui.graphics.vector.Bv3FS
    public void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI;
        if (this.mTWLV) {
            bsO5Vo();
        } else if (this.jAM6dcNA) {
            sMxPLer();
        }
        this.mTWLV = false;
        this.jAM6dcNA = false;
        BcXKTU bcXKTU = this.eLbhX59K;
        if (bcXKTU != null) {
            androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(xbU7b, this.n84TFkA9, bcXKTU, this.zDWsfFRp, null, null, 0, 56, null);
        }
        BcXKTU bcXKTU2 = this.rjljd6i;
        if (bcXKTU2 != null) {
            androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI2 = this.rtsRj;
            if (this.rJCQt16 || lx1jI2 == null) {
                androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI3 = new androidx.compose.ui.graphics.drawscope.Lx1jI(this.oZ7qYn, this.q1ORKN, this.zPJpxWz, this.qLLw0g, null, 16, null);
                this.rtsRj = lx1jI3;
                this.rJCQt16 = false;
                lx1jI = lx1jI3;
            } else {
                lx1jI = lx1jI2;
            }
            androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(xbU7b, this.n84TFkA9, bcXKTU2, this.dUI84, lx1jI, null, 0, 48, null);
        }
    }

    public final BcXKTU ivfTYNl() {
        return this.eLbhX59K;
    }

    public final void jAM6dcNA(float f10) {
        this.oZ7qYn = f10;
        this.rJCQt16 = true;
        eLbhX59K();
    }

    public final void mTWLV(int i10) {
        this.qLLw0g = i10;
        this.rJCQt16 = true;
        eLbhX59K();
    }

    public final void n84TFkA9(float f10) {
        this.uTIfLNK0 = f10;
        this.jAM6dcNA = true;
        eLbhX59K();
    }

    public final void oZ7qYn(BcXKTU bcXKTU) {
        this.eLbhX59K = bcXKTU;
        eLbhX59K();
    }

    public final WK4bFH osx7Pl0E() {
        return (WK4bFH) this.bsO5Vo.getValue();
    }

    public final void oyaOvpOs(float f10) {
        this.yxejkub = f10;
        this.jAM6dcNA = true;
        eLbhX59K();
    }

    public final void q1ORKN(int i10) {
        this.osx7Pl0E = i10;
        this.n84TFkA9.rJCQt16(i10);
        eLbhX59K();
    }

    public final void qLLw0g(List list) {
        this.ivfTYNl = list;
        this.mTWLV = true;
        eLbhX59K();
    }

    public final void rJCQt16(float f10) {
        this.q1ORKN = f10;
        this.rJCQt16 = true;
        eLbhX59K();
    }

    public final void rjljd6i(float f10) {
        this.zDWsfFRp = f10;
        eLbhX59K();
    }

    public final void rtsRj(float f10) {
        this.uYRSwDm = f10;
        this.jAM6dcNA = true;
        eLbhX59K();
    }

    public final void sMxPLer() {
        if (this.uTIfLNK0 == 0.0f && this.uYRSwDm == 1.0f) {
            this.n84TFkA9 = this.oyaOvpOs;
            return;
        }
        if (Intrinsics.areEqual(this.n84TFkA9, this.oyaOvpOs)) {
            this.n84TFkA9 = VX4rr.eszJ2B0a();
        } else {
            int iQ1ORKN = this.n84TFkA9.q1ORKN();
            this.n84TFkA9.oZ7qYn();
            this.n84TFkA9.rJCQt16(iQ1ORKN);
        }
        osx7Pl0E().eLbhX59K(this.oyaOvpOs, false);
        float length = osx7Pl0E().getLength();
        float f10 = this.uTIfLNK0;
        float f11 = this.yxejkub;
        float f12 = ((f10 + f11) % 1.0f) * length;
        float f13 = ((this.uYRSwDm + f11) % 1.0f) * length;
        if (f12 <= f13) {
            osx7Pl0E().eszJ2B0a(f12, f13, this.n84TFkA9, true);
        } else {
            osx7Pl0E().eszJ2B0a(f12, length, this.n84TFkA9, true);
            osx7Pl0E().eszJ2B0a(0.0f, f13, this.n84TFkA9, true);
        }
    }

    public String toString() {
        return this.oyaOvpOs.toString();
    }

    public final void uTIfLNK0(BcXKTU bcXKTU) {
        this.rjljd6i = bcXKTU;
        eLbhX59K();
    }

    public final void uYRSwDm(float f10) {
        this.dUI84 = f10;
        eLbhX59K();
    }

    public final void yxejkub(int i10) {
        this.zPJpxWz = i10;
        this.rJCQt16 = true;
        eLbhX59K();
    }

    public final void zPJpxWz(String str) {
        this.aXYSYCVY = str;
        eLbhX59K();
    }
}
