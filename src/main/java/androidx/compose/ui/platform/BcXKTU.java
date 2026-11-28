package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.GOAYge;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Xz7dCg;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BcXKTU implements androidx.compose.ui.node.FtRxP0tp {
    public float[] dNE3s;
    public final AndroidComposeView gmzPK;
    public boolean i2VlO;
    public PEHS84h lw3QOa;
    public androidx.compose.ui.graphics.layer.RFQ3AA8 njNibPNp;
    public boolean qLTwSRg;
    public OKFkKs sRtu3PUY;
    public final androidx.compose.ui.graphics.Uax1Qkb vo5p9AUA;
    public boolean vskcqLTQ;
    public Function0 xINpNt2d;
    public int xnFvJEz;
    public FjpcyPCD ytgMq;
    public Function2 zYD7SXW6;
    public long fdmP9GD = fxz8mb.O5Z56VT6.eszJ2B0a(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);
    public final float[] pz7TsV = EcP69.eLbhX59K(null, 1, null);
    public fxz8mb.LNd998w zigsCJW = fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null);
    public fxz8mb.AXWzg4r ca3iT = fxz8mb.AXWzg4r.Ltr;
    public final androidx.compose.ui.graphics.drawscope.MY3jR bBHqyf = new androidx.compose.ui.graphics.drawscope.MY3jR();
    public long cOkM2 = GOAYge.aXYSYCVY.eszJ2B0a();
    public final Function1 kEFka3 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            BcXKTU bcXKTU = BcXKTU.this;
            androidx.compose.ui.graphics.Wg91SLQ wg91SLQZDWsfFRp = xbU7b.oG3PNj().zDWsfFRp();
            Function2 function2 = bcXKTU.zYD7SXW6;
            if (function2 != null) {
                function2.invoke(wg91SLQZDWsfFRp, xbU7b.oG3PNj().osx7Pl0E());
            }
        }
    }

    public BcXKTU(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, androidx.compose.ui.graphics.Uax1Qkb uax1Qkb, AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = uax1Qkb;
        this.gmzPK = androidComposeView;
        this.zYD7SXW6 = function2;
        this.xINpNt2d = function0;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void aXYSYCVY(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        if (canvasZDWsfFRp.isHardwareAccelerated()) {
            qLLw0g();
            this.qLTwSRg = this.njNibPNp.n84TFkA9() > 0.0f;
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = this.bBHqyf.oG3PNj();
            lNd998wOG3PNj.rjljd6i(wg91SLQ);
            lNd998wOG3PNj.oZ7qYn(rfq3aa8);
            androidx.compose.ui.graphics.layer.N1vNRFSd.eszJ2B0a(this.bBHqyf, this.njNibPNp);
            return;
        }
        float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(this.njNibPNp.sMxPLer());
        float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(this.njNibPNp.sMxPLer());
        float fDUI84 = fZPJpxWz + fxz8mb.NUIvmoc.dUI84(this.fdmP9GD);
        float fOsx7Pl0E = fQLLw0g + fxz8mb.NUIvmoc.osx7Pl0E(this.fdmP9GD);
        if (this.njNibPNp.rjljd6i() < 1.0f) {
            PEHS84h pEHS84hEszJ2B0a = this.lw3QOa;
            if (pEHS84hEszJ2B0a == null) {
                pEHS84hEszJ2B0a = androidx.compose.ui.graphics.FsJiNjAN.eszJ2B0a();
                this.lw3QOa = pEHS84hEszJ2B0a;
            }
            pEHS84hEszJ2B0a.eLbhX59K(this.njNibPNp.rjljd6i());
            canvasZDWsfFRp.saveLayer(fZPJpxWz, fQLLw0g, fDUI84, fOsx7Pl0E, pEHS84hEszJ2B0a.bsO5Vo());
        } else {
            wg91SLQ.c1pvtY();
        }
        wg91SLQ.eLbhX59K(fZPJpxWz, fQLLw0g);
        wg91SLQ.eImdmIyv(yxejkub());
        if (this.njNibPNp.qLLw0g()) {
            uTIfLNK0(wg91SLQ);
        }
        Function2 function2 = this.zYD7SXW6;
        if (function2 != null) {
            function2.invoke(wg91SLQ, null);
        }
        wg91SLQ.rJCQt16();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public boolean dUI84(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        if (this.njNibPNp.qLLw0g()) {
            return PxxW8Q1.eLbhX59K(this.njNibPNp.uYRSwDm(), fUTIfLNK0, fUYRSwDm, null, null, 24, null);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void destroy() {
        this.zYD7SXW6 = null;
        this.xINpNt2d = null;
        this.vskcqLTQ = true;
        mTWLV(false);
        androidx.compose.ui.graphics.Uax1Qkb uax1Qkb = this.vo5p9AUA;
        if (uax1Qkb != null) {
            uax1Qkb.aXYSYCVY(this.njNibPNp);
            this.gmzPK.pfHToxF(this);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eLbhX59K(fu36n3.N1vNRFSd n1vNRFSd, boolean z10) {
        if (!z10) {
            EcP69.dUI84(yxejkub(), n1vNRFSd);
            return;
        }
        float[] fArrUYRSwDm = uYRSwDm();
        if (fArrUYRSwDm == null) {
            n1vNRFSd.dUI84(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            EcP69.dUI84(fArrUYRSwDm, n1vNRFSd);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eszJ2B0a(Function2 function2, Function0 function0) {
        androidx.compose.ui.graphics.Uax1Qkb uax1Qkb = this.vo5p9AUA;
        if (uax1Qkb == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.njNibPNp.mK94T()) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.njNibPNp = uax1Qkb.eszJ2B0a();
        this.vskcqLTQ = false;
        this.zYD7SXW6 = function2;
        this.xINpNt2d = function0;
        this.cOkM2 = GOAYge.aXYSYCVY.eszJ2B0a();
        this.qLTwSRg = false;
        this.fdmP9GD = fxz8mb.O5Z56VT6.eszJ2B0a(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);
        this.sRtu3PUY = null;
        this.xnFvJEz = 0;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void invalidate() {
        if (this.i2VlO || this.vskcqLTQ) {
            return;
        }
        this.gmzPK.invalidate();
        mTWLV(true);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public long ivfTYNl(long j10, boolean z10) {
        if (!z10) {
            return EcP69.osx7Pl0E(yxejkub(), j10);
        }
        float[] fArrUYRSwDm = uYRSwDm();
        return fArrUYRSwDm != null ? EcP69.osx7Pl0E(fArrUYRSwDm, j10) : fu36n3.W7Cnq5.aXYSYCVY.eszJ2B0a();
    }

    public final void jAM6dcNA() {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.njNibPNp;
        long jAXYSYCVY = fu36n3.GU39Hcg.zDWsfFRp(rfq3aa8.yxejkub()) ? fu36n3.SFMiYa.aXYSYCVY(fxz8mb.O5Z56VT6.ivfTYNl(this.fdmP9GD)) : rfq3aa8.yxejkub();
        EcP69.oZ7qYn(this.pz7TsV);
        float[] fArr = this.pz7TsV;
        float[] fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
        EcP69.rJCQt16(fArrELbhX59K, -fu36n3.W7Cnq5.uTIfLNK0(jAXYSYCVY), -fu36n3.W7Cnq5.uYRSwDm(jAXYSYCVY), 0.0f, 4, null);
        EcP69.uYRSwDm(fArr, fArrELbhX59K);
        float[] fArr2 = this.pz7TsV;
        float[] fArrELbhX59K2 = EcP69.eLbhX59K(null, 1, null);
        EcP69.rJCQt16(fArrELbhX59K2, rfq3aa8.c1pvtY(), rfq3aa8.eImdmIyv(), 0.0f, 4, null);
        EcP69.rjljd6i(fArrELbhX59K2, rfq3aa8.mTWLV());
        EcP69.zPJpxWz(fArrELbhX59K2, rfq3aa8.rJCQt16());
        EcP69.qLLw0g(fArrELbhX59K2, rfq3aa8.jAM6dcNA());
        EcP69.uTIfLNK0(fArrELbhX59K2, rfq3aa8.rtsRj(), rfq3aa8.oyaOvpOs(), 0.0f, 4, null);
        EcP69.uYRSwDm(fArr2, fArrELbhX59K2);
        float[] fArr3 = this.pz7TsV;
        float[] fArrELbhX59K3 = EcP69.eLbhX59K(null, 1, null);
        EcP69.rJCQt16(fArrELbhX59K3, fu36n3.W7Cnq5.uTIfLNK0(jAXYSYCVY), fu36n3.W7Cnq5.uYRSwDm(jAXYSYCVY), 0.0f, 4, null);
        EcP69.uYRSwDm(fArr3, fArrELbhX59K3);
    }

    public final void mTWLV(boolean z10) {
        if (z10 != this.i2VlO) {
            this.i2VlO = z10;
            this.gmzPK.aB0u11(this, z10);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void oZ7qYn(Xz7dCg xz7dCg) {
        boolean z10;
        int iAXYSYCVY;
        Function0 function0;
        int iWtGiK9b = xz7dCg.wtGiK9b() | this.xnFvJEz;
        this.ca3iT = xz7dCg.eImdmIyv();
        this.zigsCJW = xz7dCg.bsO5Vo();
        int i10 = iWtGiK9b & 4096;
        if (i10 != 0) {
            this.cOkM2 = xz7dCg.fDw2PHn();
        }
        if ((iWtGiK9b & 1) != 0) {
            this.njNibPNp.jNLC3lHE(xz7dCg.z3luKc());
        }
        if ((iWtGiK9b & 2) != 0) {
            this.njNibPNp.kOOHmYh(xz7dCg.d3penA());
        }
        if ((iWtGiK9b & 4) != 0) {
            this.njNibPNp.d3penA(xz7dCg.osx7Pl0E());
        }
        if ((iWtGiK9b & 8) != 0) {
            this.njNibPNp.dhljW(xz7dCg.c1pvtY());
        }
        if ((iWtGiK9b & 16) != 0) {
            this.njNibPNp.pXVfQS(xz7dCg.sMxPLer());
        }
        if ((iWtGiK9b & 32) != 0) {
            this.njNibPNp.wZvYQ(xz7dCg.egsKh());
            if (xz7dCg.egsKh() > 0.0f && !this.qLTwSRg && (function0 = this.xINpNt2d) != null) {
                function0.invoke();
            }
        }
        if ((iWtGiK9b & 64) != 0) {
            this.njNibPNp.f4bPf(xz7dCg.yxejkub());
        }
        if ((iWtGiK9b & 128) != 0) {
            this.njNibPNp.oqgjooY(xz7dCg.ydGaB1bU());
        }
        if ((iWtGiK9b & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            this.njNibPNp.gOqrBax(xz7dCg.eTQUrp());
        }
        if ((iWtGiK9b & 256) != 0) {
            this.njNibPNp.hOK23P5(xz7dCg.ceTXybVl());
        }
        if ((iWtGiK9b & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            this.njNibPNp.yiLiUsMh(xz7dCg.mK94T());
        }
        if ((iWtGiK9b & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            this.njNibPNp.myMyVU(xz7dCg.mTWLV());
        }
        if (i10 != 0) {
            if (GOAYge.ivfTYNl(this.cOkM2, GOAYge.aXYSYCVY.eszJ2B0a())) {
                this.njNibPNp.fIz14cTt(fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY());
            } else {
                this.njNibPNp.fIz14cTt(fu36n3.GU39Hcg.eszJ2B0a(GOAYge.osx7Pl0E(this.cOkM2) * fxz8mb.NUIvmoc.dUI84(this.fdmP9GD), GOAYge.dUI84(this.cOkM2) * fxz8mb.NUIvmoc.osx7Pl0E(this.fdmP9GD)));
            }
        }
        if ((iWtGiK9b & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0) {
            this.njNibPNp.sgXstV(xz7dCg.jAM6dcNA());
        }
        if ((131072 & iWtGiK9b) != 0) {
            this.njNibPNp.rrOpSI(xz7dCg.fk0tr());
        }
        if ((32768 & iWtGiK9b) != 0) {
            androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.njNibPNp;
            int iOyaOvpOs = xz7dCg.oyaOvpOs();
            androidx.compose.ui.graphics.QwG7ExJ.MY3jR mY3jR = androidx.compose.ui.graphics.QwG7ExJ.eszJ2B0a;
            if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(iOyaOvpOs, mY3jR.eszJ2B0a())) {
                iAXYSYCVY = androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eszJ2B0a();
            } else if (androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(iOyaOvpOs, mY3jR.eLbhX59K())) {
                iAXYSYCVY = androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.eLbhX59K();
            } else {
                if (!androidx.compose.ui.graphics.QwG7ExJ.ivfTYNl(iOyaOvpOs, mY3jR.aXYSYCVY())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iAXYSYCVY = androidx.compose.ui.graphics.layer.AAnYcst.eszJ2B0a.aXYSYCVY();
            }
            rfq3aa8.ydGaB1bU(iAXYSYCVY);
        }
        if (Intrinsics.areEqual(this.sRtu3PUY, xz7dCg.gA0EO())) {
            z10 = false;
        } else {
            this.sRtu3PUY = xz7dCg.gA0EO();
            rtsRj();
            z10 = true;
        }
        this.xnFvJEz = xz7dCg.wtGiK9b();
        if (iWtGiK9b != 0 || z10) {
            rJCQt16();
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void osx7Pl0E(long j10) {
        if (fxz8mb.NUIvmoc.ivfTYNl(j10, this.fdmP9GD)) {
            return;
        }
        this.fdmP9GD = j10;
        invalidate();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void qLLw0g() {
        if (this.i2VlO) {
            if (!GOAYge.ivfTYNl(this.cOkM2, GOAYge.aXYSYCVY.eszJ2B0a()) && !fxz8mb.NUIvmoc.ivfTYNl(this.njNibPNp.bsO5Vo(), this.fdmP9GD)) {
                this.njNibPNp.fIz14cTt(fu36n3.GU39Hcg.eszJ2B0a(GOAYge.osx7Pl0E(this.cOkM2) * fxz8mb.NUIvmoc.dUI84(this.fdmP9GD), GOAYge.dUI84(this.cOkM2) * fxz8mb.NUIvmoc.osx7Pl0E(this.fdmP9GD)));
            }
            this.njNibPNp.gA0EO(this.zigsCJW, this.ca3iT, this.fdmP9GD, this.kEFka3);
            mTWLV(false);
        }
    }

    public final void rJCQt16() {
        if (Build.VERSION.SDK_INT >= 26) {
            TYys0Y.eszJ2B0a.eszJ2B0a(this.gmzPK);
        } else {
            this.gmzPK.invalidate();
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void rjljd6i(float[] fArr) {
        float[] fArrUYRSwDm = uYRSwDm();
        if (fArrUYRSwDm != null) {
            EcP69.uYRSwDm(fArr, fArrUYRSwDm);
        }
    }

    public final void rtsRj() {
        Function0 function0;
        OKFkKs oKFkKs = this.sRtu3PUY;
        if (oKFkKs == null) {
            return;
        }
        androidx.compose.ui.graphics.layer.N1vNRFSd.aXYSYCVY(this.njNibPNp, oKFkKs);
        if (!(oKFkKs instanceof OKFkKs.MY3jR) || Build.VERSION.SDK_INT >= 33 || (function0 = this.xINpNt2d) == null) {
            return;
        }
        function0.invoke();
    }

    public final void uTIfLNK0(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ) {
        if (this.njNibPNp.qLLw0g()) {
            OKFkKs oKFkKsUYRSwDm = this.njNibPNp.uYRSwDm();
            if (oKFkKsUYRSwDm instanceof OKFkKs.AAnYcst) {
                androidx.compose.ui.graphics.Wg91SLQ.yxejkub(wg91SLQ, ((OKFkKs.AAnYcst) oKFkKsUYRSwDm).aXYSYCVY(), 0, 2, null);
                return;
            }
            if (!(oKFkKsUYRSwDm instanceof OKFkKs.RFQ3AA8)) {
                if (oKFkKsUYRSwDm instanceof OKFkKs.MY3jR) {
                    androidx.compose.ui.graphics.Wg91SLQ.rtsRj(wg91SLQ, ((OKFkKs.MY3jR) oKFkKsUYRSwDm).aXYSYCVY(), 0, 2, null);
                    return;
                }
                return;
            }
            FjpcyPCD fjpcyPCDEszJ2B0a = this.ytgMq;
            if (fjpcyPCDEszJ2B0a == null) {
                fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
                this.ytgMq = fjpcyPCDEszJ2B0a;
            }
            fjpcyPCDEszJ2B0a.reset();
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, ((OKFkKs.RFQ3AA8) oKFkKsUYRSwDm).aXYSYCVY(), null, 2, null);
            androidx.compose.ui.graphics.Wg91SLQ.rtsRj(wg91SLQ, fjpcyPCDEszJ2B0a, 0, 2, null);
        }
    }

    public final float[] uYRSwDm() {
        float[] fArrYxejkub = yxejkub();
        float[] fArrELbhX59K = this.dNE3s;
        if (fArrELbhX59K == null) {
            fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
            this.dNE3s = fArrELbhX59K;
        }
        if (LzHtV.eszJ2B0a(fArrYxejkub, fArrELbhX59K)) {
            return fArrELbhX59K;
        }
        return null;
    }

    public final float[] yxejkub() {
        jAM6dcNA();
        return this.pz7TsV;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zDWsfFRp(float[] fArr) {
        EcP69.uYRSwDm(fArr, yxejkub());
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zPJpxWz(long j10) {
        this.njNibPNp.htsFy(j10);
        rJCQt16();
    }
}
