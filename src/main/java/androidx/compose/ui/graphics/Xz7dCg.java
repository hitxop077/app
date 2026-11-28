package androidx.compose.ui.graphics;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Xz7dCg implements JmDWKvbs {
    public float ca3iT;
    public float fdmP9GD;
    public OKFkKs gzG2nSGx;
    public float i2VlO;
    public IeqQhX nhkrxQ;
    public int njNibPNp;
    public boolean sRtu3PUY;
    public float vskcqLTQ;
    public float xINpNt2d;
    public float zigsCJW;
    public float vo5p9AUA = 1.0f;
    public float gmzPK = 1.0f;
    public float zYD7SXW6 = 1.0f;
    public long pz7TsV = XHtY1tQ.eszJ2B0a();
    public long dNE3s = XHtY1tQ.eszJ2B0a();
    public float bBHqyf = 8.0f;
    public long xnFvJEz = GOAYge.aXYSYCVY.eszJ2B0a();
    public H2DWl cOkM2 = LuF0Mbnr.eszJ2B0a();
    public int ytgMq = QwG7ExJ.eszJ2B0a.eszJ2B0a();
    public long lw3QOa = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    public fxz8mb.LNd998w qLTwSRg = fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null);
    public fxz8mb.AXWzg4r kEFka3 = fxz8mb.AXWzg4r.Ltr;

    public final fxz8mb.LNd998w bsO5Vo() {
        return this.qLTwSRg;
    }

    public void bzHsCEa(long j10) {
        this.lw3QOa = j10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float c1pvtY() {
        return this.xINpNt2d;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float ceTXybVl() {
        return this.i2VlO;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float d3penA() {
        return this.gmzPK;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void dUI84(float f10) {
        if (this.i2VlO == f10) {
            return;
        }
        this.njNibPNp |= 256;
        this.i2VlO = f10;
    }

    public final fxz8mb.AXWzg4r eImdmIyv() {
        return this.kEFka3;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void eLbhX59K(float f10) {
        if (this.zYD7SXW6 == f10) {
            return;
        }
        this.njNibPNp |= 4;
        this.zYD7SXW6 = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float eTQUrp() {
        return this.ca3iT;
    }

    public float egsKh() {
        return this.vskcqLTQ;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public long eszJ2B0a() {
        return this.lw3QOa;
    }

    public H2DWl f4bPf() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public long fDw2PHn() {
        return this.xnFvJEz;
    }

    public IeqQhX fk0tr() {
        return this.nhkrxQ;
    }

    public final OKFkKs gA0EO() {
        return this.gzG2nSGx;
    }

    public final void gOqrBax(fxz8mb.AXWzg4r aXWzg4r) {
        this.kEFka3 = aXWzg4r;
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.qLTwSRg.getDensity();
    }

    public final void hOK23P5(fxz8mb.LNd998w lNd998w) {
        this.qLTwSRg = lNd998w;
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.qLTwSRg.hdY4U1I();
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void ivfTYNl(float f10) {
        if (this.bBHqyf == f10) {
            return;
        }
        this.njNibPNp |= EmiUtil.EMI_PLAN_REQUEST_CODE;
        this.bBHqyf = f10;
    }

    public boolean jAM6dcNA() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void jdF33N(long j10) {
        if (ANa7XE.yxejkub(this.dNE3s, j10)) {
            return;
        }
        this.njNibPNp |= 128;
        this.dNE3s = j10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float mK94T() {
        return this.zigsCJW;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float mTWLV() {
        return this.bBHqyf;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void nZaGFW(H2DWl h2DWl) {
        if (Intrinsics.areEqual(this.cOkM2, h2DWl)) {
            return;
        }
        this.njNibPNp |= 8192;
        this.cOkM2 = h2DWl;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void nyeBEo(long j10) {
        if (ANa7XE.yxejkub(this.pz7TsV, j10)) {
            return;
        }
        this.njNibPNp |= 64;
        this.pz7TsV = j10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void oZ7qYn(float f10) {
        if (this.zigsCJW == f10) {
            return;
        }
        this.njNibPNp |= ConstantsKt.MINIMUM_BLOCK_SIZE;
        this.zigsCJW = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void oqgjooY(long j10) {
        if (GOAYge.ivfTYNl(this.xnFvJEz, j10)) {
            return;
        }
        this.njNibPNp |= 4096;
        this.xnFvJEz = j10;
    }

    public float osx7Pl0E() {
        return this.zYD7SXW6;
    }

    public int oyaOvpOs() {
        return this.ytgMq;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void q1ORKN(float f10) {
        if (this.gmzPK == f10) {
            return;
        }
        this.njNibPNp |= 2;
        this.gmzPK = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void qLLw0g(IeqQhX ieqQhX) {
        if (Intrinsics.areEqual(this.nhkrxQ, ieqQhX)) {
            return;
        }
        this.njNibPNp |= 131072;
        this.nhkrxQ = ieqQhX;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void rJCQt16(boolean z10) {
        if (this.sRtu3PUY != z10) {
            this.njNibPNp |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            this.sRtu3PUY = z10;
        }
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void rjljd6i(float f10) {
        if (this.ca3iT == f10) {
            return;
        }
        this.njNibPNp |= RedirectTrail.MAX_SERIALIZED_LEN;
        this.ca3iT = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void rtsRj(float f10) {
        if (this.vskcqLTQ == f10) {
            return;
        }
        this.njNibPNp |= 32;
        this.vskcqLTQ = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float sMxPLer() {
        return this.fdmP9GD;
    }

    public final void sVizei() {
        zPJpxWz(1.0f);
        q1ORKN(1.0f);
        eLbhX59K(1.0f);
        uTIfLNK0(0.0f);
        zDWsfFRp(0.0f);
        rtsRj(0.0f);
        nyeBEo(XHtY1tQ.eszJ2B0a());
        jdF33N(XHtY1tQ.eszJ2B0a());
        dUI84(0.0f);
        oZ7qYn(0.0f);
        rjljd6i(0.0f);
        ivfTYNl(8.0f);
        oqgjooY(GOAYge.aXYSYCVY.eszJ2B0a());
        nZaGFW(LuF0Mbnr.eszJ2B0a());
        rJCQt16(false);
        qLLw0g(null);
        uYRSwDm(QwG7ExJ.eszJ2B0a.eszJ2B0a());
        bzHsCEa(fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a());
        this.gzG2nSGx = null;
        this.njNibPNp = 0;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void uTIfLNK0(float f10) {
        if (this.xINpNt2d == f10) {
            return;
        }
        this.njNibPNp |= 8;
        this.xINpNt2d = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void uYRSwDm(int i10) {
        if (QwG7ExJ.ivfTYNl(this.ytgMq, i10)) {
            return;
        }
        this.njNibPNp |= p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
        this.ytgMq = i10;
    }

    public final void wZvYQ() {
        this.gzG2nSGx = f4bPf().eszJ2B0a(eszJ2B0a(), this.kEFka3, this.qLTwSRg);
    }

    public final int wtGiK9b() {
        return this.njNibPNp;
    }

    public long ydGaB1bU() {
        return this.dNE3s;
    }

    public long yxejkub() {
        return this.pz7TsV;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public float z3luKc() {
        return this.vo5p9AUA;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void zDWsfFRp(float f10) {
        if (this.fdmP9GD == f10) {
            return;
        }
        this.njNibPNp |= 16;
        this.fdmP9GD = f10;
    }

    @Override // androidx.compose.ui.graphics.JmDWKvbs
    public void zPJpxWz(float f10) {
        if (this.vo5p9AUA == f10) {
            return;
        }
        this.njNibPNp |= 1;
        this.vo5p9AUA = f10;
    }
}
