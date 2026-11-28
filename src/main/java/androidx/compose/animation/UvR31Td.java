package androidx.compose.animation;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.B7jyquGm;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.IvVqPzQ;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.LzHtV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td implements ZKBAd, B7jyquGm {
    public FjpcyPCD dNE3s;
    public final FjjWA4N fdmP9GD;
    public final FjjWA4N gmzPK;
    public final BcXKTU njNibPNp;
    public final FjjWA4N pz7TsV;
    public final FjjWA4N vo5p9AUA;
    public final FjjWA4N vskcqLTQ;
    public final FjjWA4N xINpNt2d;
    public final FjjWA4N zYD7SXW6;
    public UvR31Td zigsCJW;
    public Function0 i2VlO = MY3jR.INSTANCE;
    public final FjjWA4N ca3iT = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    public UvR31Td(QChIE25g qChIE25g, VVpVRy vVpVRy, O0DWnU.AAnYcst aAnYcst, boolean z10, O0DWnU.MY3jR mY3jR, boolean z11, O0DWnU.RFQ3AA8 rfq3aa8, float f10) {
        this.njNibPNp = IvVqPzQ.eszJ2B0a(f10);
        this.vo5p9AUA = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z11), null, 2, null);
        this.gmzPK = AWBQ0Hz.ivfTYNl(qChIE25g, null, 2, null);
        this.zYD7SXW6 = AWBQ0Hz.ivfTYNl(vVpVRy, null, 2, null);
        this.xINpNt2d = AWBQ0Hz.ivfTYNl(aAnYcst, null, 2, null);
        this.fdmP9GD = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z10), null, 2, null);
        this.vskcqLTQ = AWBQ0Hz.ivfTYNl(mY3jR, null, 2, null);
        this.pz7TsV = AWBQ0Hz.ivfTYNl(rfq3aa8, null, 2, null);
    }

    @Override // androidx.compose.animation.ZKBAd
    public void aXYSYCVY(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8Osx7Pl0E = osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null && yxejkub()) {
            if (uTIfLNK0().eLbhX59K() == null) {
                throw new IllegalArgumentException("Error: current bounds not set yet.");
            }
            fu36n3.HicDZW hicDZWELbhX59K = uTIfLNK0().eLbhX59K();
            Unit unit = null;
            fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = hicDZWELbhX59K != null ? fu36n3.W7Cnq5.zDWsfFRp(hicDZWELbhX59K.uTIfLNK0()) : null;
            Intrinsics.checkNotNull(w7Cnq5ZDWsfFRp);
            long jBsO5Vo = w7Cnq5ZDWsfFRp.bsO5Vo();
            float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(jBsO5Vo);
            float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(jBsO5Vo);
            FjpcyPCD fjpcyPCD = this.dNE3s;
            if (fjpcyPCD != null) {
                int iAXYSYCVY = LzHtV.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
                long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
                lNd998wOG3PNj.zDWsfFRp().c1pvtY();
                try {
                    lNd998wOG3PNj.dUI84().ivfTYNl(fjpcyPCD, iAXYSYCVY);
                    xbU7b.oG3PNj().dUI84().eLbhX59K(fUTIfLNK0, fUYRSwDm);
                    try {
                        androidx.compose.ui.graphics.layer.N1vNRFSd.eszJ2B0a(xbU7b, rfq3aa8Osx7Pl0E);
                        xbU7b.oG3PNj().dUI84().eLbhX59K(-fUTIfLNK0, -fUYRSwDm);
                        lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                        lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
                        unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        xbU7b.oG3PNj().dUI84().eLbhX59K(-fUTIfLNK0, -fUYRSwDm);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                    lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
                    throw th3;
                }
            }
            if (unit == null) {
                xbU7b.oG3PNj().dUI84().eLbhX59K(fUTIfLNK0, fUYRSwDm);
                try {
                    androidx.compose.ui.graphics.layer.N1vNRFSd.eszJ2B0a(xbU7b, rfq3aa8Osx7Pl0E);
                } finally {
                    xbU7b.oG3PNj().dUI84().eLbhX59K(-fUTIfLNK0, -fUYRSwDm);
                }
            }
        }
    }

    public final void bsO5Vo(O0DWnU.MY3jR mY3jR) {
        this.vskcqLTQ.setValue(mY3jR);
    }

    public final void c1pvtY(O0DWnU.AAnYcst aAnYcst) {
        this.xINpNt2d.setValue(aAnYcst);
    }

    public final long dUI84() {
        Object objInvoke = this.i2VlO.invoke();
        if (objInvoke != null) {
            return fxz8mb.O5Z56VT6.ivfTYNl(((androidx.compose.ui.layout.Jg4Z0Io9) objInvoke).aXYSYCVY());
        }
        throw new IllegalArgumentException(("Error: lookahead coordinates is null for " + uTIfLNK0().ivfTYNl() + '.').toString());
    }

    public final void eImdmIyv(boolean z10) {
        this.vo5p9AUA.setValue(Boolean.valueOf(z10));
    }

    public final long eLbhX59K() {
        Object objInvoke = this.i2VlO.invoke();
        if (objInvoke == null) {
            throw new IllegalArgumentException("Error: lookahead coordinates is null.");
        }
        return uTIfLNK0().osx7Pl0E().dUI84().bzHsCEa((androidx.compose.ui.layout.Jg4Z0Io9) objInvoke, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    public final void eTQUrp(QChIE25g qChIE25g) {
        this.gmzPK.setValue(qChIE25g);
    }

    @Override // androidx.compose.animation.ZKBAd
    public float eszJ2B0a() {
        return this.njNibPNp.eszJ2B0a();
    }

    public final FjpcyPCD ivfTYNl() {
        return this.dNE3s;
    }

    public final void jAM6dcNA(VVpVRy vVpVRy) {
        this.zYD7SXW6.setValue(vVpVRy);
    }

    public final void mK94T(boolean z10) {
        this.fdmP9GD.setValue(Boolean.valueOf(z10));
    }

    public final boolean mTWLV() {
        if (uTIfLNK0().zDWsfFRp()) {
            return !yxejkub() && uYRSwDm();
        }
        return true;
    }

    public final void n84TFkA9(Function0 function0) {
        this.i2VlO = function0;
    }

    public final void nyeBEo(O0DWnU.RFQ3AA8 rfq3aa8) {
        this.pz7TsV.setValue(rfq3aa8);
    }

    public final O0DWnU.MY3jR oZ7qYn() {
        return (O0DWnU.MY3jR) this.vskcqLTQ.getValue();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onForgotten() {
        uTIfLNK0().osx7Pl0E().zPJpxWz(this);
        uTIfLNK0().oyaOvpOs();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onRemembered() {
        uTIfLNK0().osx7Pl0E().rjljd6i(this);
        uTIfLNK0().oyaOvpOs();
    }

    public final androidx.compose.ui.graphics.layer.RFQ3AA8 osx7Pl0E() {
        return (androidx.compose.ui.graphics.layer.RFQ3AA8) this.ca3iT.getValue();
    }

    public final void oyaOvpOs(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        this.ca3iT.setValue(rfq3aa8);
    }

    public final boolean q1ORKN() {
        return ((Boolean) this.fdmP9GD.getValue()).booleanValue();
    }

    public final boolean qLLw0g() {
        return ((Boolean) this.vo5p9AUA.getValue()).booleanValue();
    }

    public final O0DWnU.RFQ3AA8 rJCQt16() {
        return (O0DWnU.RFQ3AA8) this.pz7TsV.getValue();
    }

    public UvR31Td rjljd6i() {
        return this.zigsCJW;
    }

    public final void rtsRj(FjpcyPCD fjpcyPCD) {
        this.dNE3s = fjpcyPCD;
    }

    public void sMxPLer(UvR31Td uvR31Td) {
        this.zigsCJW = uvR31Td;
    }

    public final QChIE25g uTIfLNK0() {
        return (QChIE25g) this.gmzPK.getValue();
    }

    public final boolean uYRSwDm() {
        return Intrinsics.areEqual(uTIfLNK0().rjljd6i(), this) || !q1ORKN();
    }

    public void wtGiK9b(float f10) {
        this.njNibPNp.mTWLV(f10);
    }

    public final boolean yxejkub() {
        return uYRSwDm() && uTIfLNK0().zDWsfFRp() && qLLw0g();
    }

    public final VVpVRy zDWsfFRp() {
        return (VVpVRy) this.zYD7SXW6.getValue();
    }

    public final O0DWnU.AAnYcst zPJpxWz() {
        return (O0DWnU.AAnYcst) this.xINpNt2d.getValue();
    }

    @Override // androidx.compose.runtime.B7jyquGm
    public void onAbandoned() {
    }
}
