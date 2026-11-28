package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.VX4rr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends Bv3FS {
    public float[] aXYSYCVY;
    public boolean dUI84;
    public final List eLbhX59K;
    public long ivfTYNl;
    public float jAM6dcNA;
    public float mTWLV;
    public FjpcyPCD oZ7qYn;
    public List osx7Pl0E;
    public float q1ORKN;
    public String qLLw0g;
    public float rJCQt16;
    public Function1 rjljd6i;
    public boolean rtsRj;
    public float uTIfLNK0;
    public float uYRSwDm;
    public float yxejkub;
    public boolean zDWsfFRp;
    public final Function1 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Bv3FS) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Bv3FS bv3FS) {
            RFQ3AA8.this.uYRSwDm(bv3FS);
            Function1 function1AXYSYCVY = RFQ3AA8.this.aXYSYCVY();
            if (function1AXYSYCVY != null) {
                function1AXYSYCVY.invoke(bv3FS);
            }
        }
    }

    public RFQ3AA8() {
        super(null);
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = true;
        this.ivfTYNl = ANa7XE.aXYSYCVY.osx7Pl0E();
        this.osx7Pl0E = U080F.ivfTYNl();
        this.dUI84 = true;
        this.zPJpxWz = new MY3jR();
        this.qLLw0g = "";
        this.yxejkub = 1.0f;
        this.mTWLV = 1.0f;
        this.rtsRj = true;
    }

    @Override // androidx.compose.ui.graphics.vector.Bv3FS
    public Function1 aXYSYCVY() {
        return this.rjljd6i;
    }

    public final void bsO5Vo(float f10) {
        this.rJCQt16 = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final void c1pvtY() {
        if (oZ7qYn()) {
            FjpcyPCD fjpcyPCDEszJ2B0a = this.oZ7qYn;
            if (fjpcyPCDEszJ2B0a == null) {
                fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
                this.oZ7qYn = fjpcyPCDEszJ2B0a;
            }
            Lx1jI.eLbhX59K(this.osx7Pl0E, fjpcyPCDEszJ2B0a);
        }
    }

    public final long dUI84() {
        return this.ivfTYNl;
    }

    public final void eImdmIyv() {
        float[] fArrELbhX59K = this.aXYSYCVY;
        if (fArrELbhX59K == null) {
            fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
            this.aXYSYCVY = fArrELbhX59K;
        } else {
            EcP69.oZ7qYn(fArrELbhX59K);
        }
        float[] fArr = fArrELbhX59K;
        EcP69.rJCQt16(fArr, this.uTIfLNK0 + this.rJCQt16, this.uYRSwDm + this.jAM6dcNA, 0.0f, 4, null);
        EcP69.qLLw0g(fArr, this.q1ORKN);
        EcP69.q1ORKN(fArr, this.yxejkub, this.mTWLV, 1.0f);
        EcP69.rJCQt16(fArr, -this.uTIfLNK0, -this.uYRSwDm, 0.0f, 4, null);
    }

    @Override // androidx.compose.ui.graphics.vector.Bv3FS
    public void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        if (this.rtsRj) {
            eImdmIyv();
            this.rtsRj = false;
        }
        if (this.dUI84) {
            c1pvtY();
            this.dUI84 = false;
        }
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
        long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
        try {
            androidx.compose.ui.graphics.drawscope.GU39Hcg gU39HcgDUI84 = lNd998wOG3PNj.dUI84();
            float[] fArr = this.aXYSYCVY;
            if (fArr != null) {
                gU39HcgDUI84.zDWsfFRp(EcP69.eszJ2B0a(fArr).jAM6dcNA());
            }
            FjpcyPCD fjpcyPCD = this.oZ7qYn;
            if (oZ7qYn() && fjpcyPCD != null) {
                androidx.compose.ui.graphics.drawscope.GU39Hcg.zPJpxWz(gU39HcgDUI84, fjpcyPCD, 0, 2, null);
            }
            List list = this.eLbhX59K;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Bv3FS) list.get(i10)).eszJ2B0a(xbU7b);
            }
        } finally {
            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
        }
    }

    public final void jAM6dcNA(float f10) {
        this.uYRSwDm = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final void mTWLV(String str) {
        this.qLLw0g = str;
        eLbhX59K();
    }

    public final void n84TFkA9(float f10) {
        this.mTWLV = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final boolean oZ7qYn() {
        return !this.osx7Pl0E.isEmpty();
    }

    public final int osx7Pl0E() {
        return this.eLbhX59K.size();
    }

    public final void oyaOvpOs(float f10) {
        this.yxejkub = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final void q1ORKN(BcXKTU bcXKTU) {
        if (this.zDWsfFRp && bcXKTU != null) {
            if (bcXKTU instanceof BB13E1gA) {
                uTIfLNK0(((BB13E1gA) bcXKTU).eszJ2B0a());
            } else {
                qLLw0g();
            }
        }
    }

    public final void qLLw0g() {
        this.zDWsfFRp = false;
        this.ivfTYNl = ANa7XE.aXYSYCVY.osx7Pl0E();
    }

    public final void rJCQt16(float f10) {
        this.uTIfLNK0 = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final void rjljd6i(int i10, Bv3FS bv3FS) {
        if (i10 < osx7Pl0E()) {
            this.eLbhX59K.set(i10, bv3FS);
        } else {
            this.eLbhX59K.add(bv3FS);
        }
        uYRSwDm(bv3FS);
        bv3FS.zDWsfFRp(this.zPJpxWz);
        eLbhX59K();
    }

    public final void rtsRj(float f10) {
        this.q1ORKN = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public final void sMxPLer(float f10) {
        this.jAM6dcNA = f10;
        this.rtsRj = true;
        eLbhX59K();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VGroup: ");
        sb2.append(this.qLLw0g);
        List list = this.eLbhX59K;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Bv3FS bv3FS = (Bv3FS) list.get(i10);
            sb2.append("\t");
            sb2.append(bv3FS.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public final void uTIfLNK0(long j10) {
        if (this.zDWsfFRp && j10 != 16) {
            long j11 = this.ivfTYNl;
            if (j11 == 16) {
                this.ivfTYNl = j10;
            } else {
                if (U080F.osx7Pl0E(j11, j10)) {
                    return;
                }
                qLLw0g();
            }
        }
    }

    public final void uYRSwDm(Bv3FS bv3FS) {
        if (bv3FS instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) bv3FS;
            q1ORKN(w7Cnq5.ivfTYNl());
            q1ORKN(w7Cnq5.dUI84());
        } else if (bv3FS instanceof RFQ3AA8) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) bv3FS;
            if (rfq3aa8.zDWsfFRp && this.zDWsfFRp) {
                uTIfLNK0(rfq3aa8.ivfTYNl);
            } else {
                qLLw0g();
            }
        }
    }

    public final void yxejkub(List list) {
        this.osx7Pl0E = list;
        this.dUI84 = true;
        eLbhX59K();
    }

    @Override // androidx.compose.ui.graphics.vector.Bv3FS
    public void zDWsfFRp(Function1 function1) {
        this.rjljd6i = function1;
    }

    public final boolean zPJpxWz() {
        return this.zDWsfFRp;
    }
}
