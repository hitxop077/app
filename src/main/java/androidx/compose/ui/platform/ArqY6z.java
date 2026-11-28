package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import androidx.compose.ui.graphics.EcP69;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.GOAYge;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.PEHS84h;
import androidx.compose.ui.graphics.Xz7dCg;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ArqY6z implements androidx.compose.ui.node.FtRxP0tp {
    public int bBHqyf;
    public final KpPYc30 ca3iT;
    public boolean fdmP9GD;
    public Function0 gmzPK;
    public final AndroidComposeView njNibPNp;
    public PEHS84h pz7TsV;
    public Function2 vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean zYD7SXW6;
    public static final AAnYcst xnFvJEz = new AAnYcst(null);
    public static final int cOkM2 = 8;
    public static final Function2 sRtu3PUY = MY3jR.INSTANCE;
    public final HUx1xD xINpNt2d = new HUx1xD();
    public final CpUzy dNE3s = new CpUzy(sRtu3PUY);
    public final androidx.compose.ui.graphics.ZIAa4n i2VlO = new androidx.compose.ui.graphics.ZIAa4n();
    public long zigsCJW = GOAYge.aXYSYCVY.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((KpPYc30) obj, (Matrix) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(KpPYc30 kpPYc30, Matrix matrix) {
            kpPYc30.c1pvtY(matrix);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Function2<androidx.compose.ui.graphics.Wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8, Unit> $drawBlock;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super androidx.compose.ui.graphics.Wg91SLQ, ? super androidx.compose.ui.graphics.layer.RFQ3AA8, Unit> function2) {
            super(1);
            this.$drawBlock = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.Wg91SLQ) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ) {
            this.$drawBlock.invoke(wg91SLQ, null);
        }
    }

    public ArqY6z(AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.njNibPNp = androidComposeView;
        this.vo5p9AUA = function2;
        this.gmzPK = function0;
        KpPYc30 mHwrO = Build.VERSION.SDK_INT >= 29 ? new MHwrO(androidComposeView) : new XaeRKn(androidComposeView);
        mHwrO.sMxPLer(true);
        mHwrO.rtsRj(false);
        this.ca3iT = mHwrO;
    }

    private final void uTIfLNK0(boolean z10) {
        if (z10 != this.zYD7SXW6) {
            this.zYD7SXW6 = z10;
            this.njNibPNp.aB0u11(this, z10);
        }
    }

    private final void uYRSwDm() {
        if (Build.VERSION.SDK_INT >= 26) {
            TYys0Y.eszJ2B0a.eszJ2B0a(this.njNibPNp);
        } else {
            this.njNibPNp.invalidate();
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void aXYSYCVY(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        if (canvasZDWsfFRp.isHardwareAccelerated()) {
            qLLw0g();
            boolean z10 = this.ca3iT.d3penA() > 0.0f;
            this.vskcqLTQ = z10;
            if (z10) {
                wg91SLQ.oyaOvpOs();
            }
            this.ca3iT.rJCQt16(canvasZDWsfFRp);
            if (this.vskcqLTQ) {
                wg91SLQ.zPJpxWz();
                return;
            }
            return;
        }
        float fYxejkub = this.ca3iT.yxejkub();
        float fFk0tr = this.ca3iT.fk0tr();
        float fAXYSYCVY = this.ca3iT.aXYSYCVY();
        float fMK94T = this.ca3iT.mK94T();
        if (this.ca3iT.eszJ2B0a() < 1.0f) {
            PEHS84h pEHS84hEszJ2B0a = this.pz7TsV;
            if (pEHS84hEszJ2B0a == null) {
                pEHS84hEszJ2B0a = androidx.compose.ui.graphics.FsJiNjAN.eszJ2B0a();
                this.pz7TsV = pEHS84hEszJ2B0a;
            }
            pEHS84hEszJ2B0a.eLbhX59K(this.ca3iT.eszJ2B0a());
            canvasZDWsfFRp.saveLayer(fYxejkub, fFk0tr, fAXYSYCVY, fMK94T, pEHS84hEszJ2B0a.bsO5Vo());
        } else {
            wg91SLQ.c1pvtY();
        }
        wg91SLQ.eLbhX59K(fYxejkub, fFk0tr);
        wg91SLQ.eImdmIyv(this.dNE3s.aXYSYCVY(this.ca3iT));
        q1ORKN(wg91SLQ);
        Function2 function2 = this.vo5p9AUA;
        if (function2 != null) {
            function2.invoke(wg91SLQ, null);
        }
        wg91SLQ.rJCQt16();
        uTIfLNK0(false);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public boolean dUI84(long j10) {
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(j10);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(j10);
        if (this.ca3iT.mTWLV()) {
            return 0.0f <= fUTIfLNK0 && fUTIfLNK0 < ((float) this.ca3iT.getWidth()) && 0.0f <= fUYRSwDm && fUYRSwDm < ((float) this.ca3iT.getHeight());
        }
        if (this.ca3iT.bsO5Vo()) {
            return this.xINpNt2d.osx7Pl0E(j10);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void destroy() {
        if (this.ca3iT.osx7Pl0E()) {
            this.ca3iT.jAM6dcNA();
        }
        this.vo5p9AUA = null;
        this.gmzPK = null;
        this.fdmP9GD = true;
        uTIfLNK0(false);
        this.njNibPNp.cSo0B();
        this.njNibPNp.pfHToxF(this);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eLbhX59K(fu36n3.N1vNRFSd n1vNRFSd, boolean z10) {
        if (!z10) {
            EcP69.dUI84(this.dNE3s.aXYSYCVY(this.ca3iT), n1vNRFSd);
            return;
        }
        float[] fArrEszJ2B0a = this.dNE3s.eszJ2B0a(this.ca3iT);
        if (fArrEszJ2B0a == null) {
            n1vNRFSd.dUI84(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            EcP69.dUI84(fArrEszJ2B0a, n1vNRFSd);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void eszJ2B0a(Function2 function2, Function0 function0) {
        uTIfLNK0(false);
        this.fdmP9GD = false;
        this.vskcqLTQ = false;
        this.zigsCJW = GOAYge.aXYSYCVY.eszJ2B0a();
        this.vo5p9AUA = function2;
        this.gmzPK = function0;
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void invalidate() {
        if (this.zYD7SXW6 || this.fdmP9GD) {
            return;
        }
        this.njNibPNp.invalidate();
        uTIfLNK0(true);
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public long ivfTYNl(long j10, boolean z10) {
        if (!z10) {
            return EcP69.osx7Pl0E(this.dNE3s.aXYSYCVY(this.ca3iT), j10);
        }
        float[] fArrEszJ2B0a = this.dNE3s.eszJ2B0a(this.ca3iT);
        return fArrEszJ2B0a != null ? EcP69.osx7Pl0E(fArrEszJ2B0a, j10) : fu36n3.W7Cnq5.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void oZ7qYn(Xz7dCg xz7dCg) {
        Function0 function0;
        int iWtGiK9b = xz7dCg.wtGiK9b() | this.bBHqyf;
        int i10 = iWtGiK9b & 4096;
        if (i10 != 0) {
            this.zigsCJW = xz7dCg.fDw2PHn();
        }
        boolean z10 = false;
        boolean z11 = this.ca3iT.bsO5Vo() && !this.xINpNt2d.ivfTYNl();
        if ((iWtGiK9b & 1) != 0) {
            this.ca3iT.zPJpxWz(xz7dCg.z3luKc());
        }
        if ((iWtGiK9b & 2) != 0) {
            this.ca3iT.q1ORKN(xz7dCg.d3penA());
        }
        if ((iWtGiK9b & 4) != 0) {
            this.ca3iT.eLbhX59K(xz7dCg.osx7Pl0E());
        }
        if ((iWtGiK9b & 8) != 0) {
            this.ca3iT.uTIfLNK0(xz7dCg.c1pvtY());
        }
        if ((iWtGiK9b & 16) != 0) {
            this.ca3iT.zDWsfFRp(xz7dCg.sMxPLer());
        }
        if ((iWtGiK9b & 32) != 0) {
            this.ca3iT.oyaOvpOs(xz7dCg.egsKh());
        }
        if ((iWtGiK9b & 64) != 0) {
            this.ca3iT.z3luKc(androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(xz7dCg.yxejkub()));
        }
        if ((iWtGiK9b & 128) != 0) {
            this.ca3iT.ceTXybVl(androidx.compose.ui.graphics.IvVqPzQ.qLLw0g(xz7dCg.ydGaB1bU()));
        }
        if ((iWtGiK9b & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            this.ca3iT.rjljd6i(xz7dCg.eTQUrp());
        }
        if ((iWtGiK9b & 256) != 0) {
            this.ca3iT.dUI84(xz7dCg.ceTXybVl());
        }
        if ((iWtGiK9b & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            this.ca3iT.oZ7qYn(xz7dCg.mK94T());
        }
        if ((iWtGiK9b & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            this.ca3iT.ivfTYNl(xz7dCg.mTWLV());
        }
        if (i10 != 0) {
            this.ca3iT.eTQUrp(GOAYge.osx7Pl0E(this.zigsCJW) * this.ca3iT.getWidth());
            this.ca3iT.nyeBEo(GOAYge.dUI84(this.zigsCJW) * this.ca3iT.getHeight());
        }
        boolean z12 = xz7dCg.jAM6dcNA() && xz7dCg.f4bPf() != LuF0Mbnr.eszJ2B0a();
        if ((iWtGiK9b & 24576) != 0) {
            this.ca3iT.jdF33N(z12);
            this.ca3iT.rtsRj(xz7dCg.jAM6dcNA() && xz7dCg.f4bPf() == LuF0Mbnr.eszJ2B0a());
        }
        if ((131072 & iWtGiK9b) != 0) {
            this.ca3iT.qLLw0g(xz7dCg.fk0tr());
        }
        if ((32768 & iWtGiK9b) != 0) {
            this.ca3iT.uYRSwDm(xz7dCg.oyaOvpOs());
        }
        boolean zOZ7qYn = this.xINpNt2d.oZ7qYn(xz7dCg.gA0EO(), xz7dCg.osx7Pl0E(), z12, xz7dCg.egsKh(), xz7dCg.eszJ2B0a());
        if (this.xINpNt2d.eLbhX59K()) {
            this.ca3iT.wtGiK9b(this.xINpNt2d.aXYSYCVY());
        }
        if (z12 && !this.xINpNt2d.ivfTYNl()) {
            z10 = true;
        }
        if (z11 != z10 || (z10 && zOZ7qYn)) {
            invalidate();
        } else {
            uYRSwDm();
        }
        if (!this.vskcqLTQ && this.ca3iT.d3penA() > 0.0f && (function0 = this.gmzPK) != null) {
            function0.invoke();
        }
        if ((iWtGiK9b & 7963) != 0) {
            this.dNE3s.eLbhX59K();
        }
        this.bBHqyf = xz7dCg.wtGiK9b();
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void osx7Pl0E(long j10) {
        int iDUI84 = fxz8mb.NUIvmoc.dUI84(j10);
        int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(j10);
        this.ca3iT.eTQUrp(GOAYge.osx7Pl0E(this.zigsCJW) * iDUI84);
        this.ca3iT.nyeBEo(GOAYge.dUI84(this.zigsCJW) * iOsx7Pl0E);
        KpPYc30 kpPYc30 = this.ca3iT;
        if (kpPYc30.gA0EO(kpPYc30.yxejkub(), this.ca3iT.fk0tr(), this.ca3iT.yxejkub() + iDUI84, this.ca3iT.fk0tr() + iOsx7Pl0E)) {
            this.ca3iT.wtGiK9b(this.xINpNt2d.aXYSYCVY());
            invalidate();
            this.dNE3s.eLbhX59K();
        }
    }

    public final void q1ORKN(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ) {
        if (this.ca3iT.bsO5Vo() || this.ca3iT.mTWLV()) {
            this.xINpNt2d.eszJ2B0a(wg91SLQ);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void qLLw0g() {
        if (this.zYD7SXW6 || !this.ca3iT.osx7Pl0E()) {
            FjpcyPCD fjpcyPCDZDWsfFRp = (!this.ca3iT.bsO5Vo() || this.xINpNt2d.ivfTYNl()) ? null : this.xINpNt2d.zDWsfFRp();
            Function2 function2 = this.vo5p9AUA;
            if (function2 != null) {
                this.ca3iT.egsKh(this.i2VlO, fjpcyPCDZDWsfFRp, new RFQ3AA8(function2));
            }
            uTIfLNK0(false);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void rjljd6i(float[] fArr) {
        float[] fArrEszJ2B0a = this.dNE3s.eszJ2B0a(this.ca3iT);
        if (fArrEszJ2B0a != null) {
            EcP69.uYRSwDm(fArr, fArrEszJ2B0a);
        }
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zDWsfFRp(float[] fArr) {
        EcP69.uYRSwDm(fArr, this.dNE3s.aXYSYCVY(this.ca3iT));
    }

    @Override // androidx.compose.ui.node.FtRxP0tp
    public void zPJpxWz(long j10) {
        int iYxejkub = this.ca3iT.yxejkub();
        int iFk0tr = this.ca3iT.fk0tr();
        int iZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(j10);
        int iQLLw0g = fxz8mb.SFMiYa.qLLw0g(j10);
        if (iYxejkub == iZPJpxWz && iFk0tr == iQLLw0g) {
            return;
        }
        if (iYxejkub != iZPJpxWz) {
            this.ca3iT.eImdmIyv(iZPJpxWz - iYxejkub);
        }
        if (iFk0tr != iQLLw0g) {
            this.ca3iT.n84TFkA9(iQLLw0g - iFk0tr);
        }
        uYRSwDm();
        this.dNE3s.eLbhX59K();
    }
}
