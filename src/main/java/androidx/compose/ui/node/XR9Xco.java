package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Jgaqro;
import androidx.compose.ui.graphics.PEHS84h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco extends DrXCNOo9 {
    public static final MY3jR jG3Kcwxd = new MY3jR(null);
    public static final PEHS84h pLwVUFgf;
    public final LzHtV rIHX3;
    public YcaGN rVVCuD;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends YcaGN {
        public AAnYcst() {
            super(XR9Xco.this);
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int ax4dV(int i10) {
            return jwHWK().ixFdeR(i10);
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int gOqrBax(int i10) {
            return jwHWK().pjLCAo(i10);
        }

        @Override // androidx.compose.ui.node.YcaGN
        public void gUh8W() {
            UjGBKKw.MY3jR mY3jROqgjooY = jwHWK().oqgjooY();
            Intrinsics.checkNotNull(mY3jROqgjooY);
            mY3jROqgjooY.lLajV96G();
        }

        @Override // androidx.compose.ui.node.QLaNltKD
        public int leZeY(androidx.compose.ui.layout.MY3jR mY3jR) {
            Integer num = (Integer) aaT6EaG().wtGiK9b().get(mY3jR);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            hOufK().put(mY3jR, Integer.valueOf(iIntValue));
            return iIntValue;
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int oFBLnx7(int i10) {
            return jwHWK().wzitIAJ8(i10);
        }

        @Override // androidx.compose.ui.layout.QChIE25g
        public androidx.compose.ui.layout.CuakH3s9 pIeOLUO0(long j10) {
            pe41HzYS(j10);
            androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = jwHWK().cNOKsX();
            int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
                int i10 = 0;
                do {
                    UjGBKKw.MY3jR mY3jROqgjooY = ((EY5bX) objArrOyaOvpOs[i10]).oqgjooY();
                    Intrinsics.checkNotNull(mY3jROqgjooY);
                    mY3jROqgjooY.rGuJugJ(EY5bX.W7Cnq5.NotUsed);
                    i10++;
                } while (i10 < iBsO5Vo);
            }
            uGNMI(jwHWK().zlPyDfl().mo12measure3p2s80s(this, jwHWK().ceTXybVl(), j10));
            return this;
        }

        @Override // androidx.compose.ui.node.YcaGN, androidx.compose.ui.layout.Gyx10a
        public int zgyCN88q(int i10) {
            return jwHWK().g6RGH0(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        PEHS84h pEHS84hEszJ2B0a = androidx.compose.ui.graphics.FsJiNjAN.eszJ2B0a();
        pEHS84hEszJ2B0a.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.zDWsfFRp());
        pEHS84hEszJ2B0a.mK94T(1.0f);
        pEHS84hEszJ2B0a.eImdmIyv(Jgaqro.eszJ2B0a.aXYSYCVY());
        pLwVUFgf = pEHS84hEszJ2B0a;
    }

    public XR9Xco(EY5bX eY5bX) {
        super(eY5bX);
        this.rIHX3 = new LzHtV();
        yFlnvGrD().mnnFu(this);
        this.rVVCuD = eY5bX.htsFy() != null ? new AAnYcst() : null;
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int ax4dV(int i10) {
        return jwHWK().k85yoboL(i10);
    }

    @Override // androidx.compose.ui.node.DrXCNOo9, androidx.compose.ui.layout.CuakH3s9
    public void bYzRfh(long j10, float f10, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        super.bYzRfh(j10, f10, rfq3aa8);
        f65E22u();
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    /* JADX INFO: renamed from: dPwO8aR, reason: merged with bridge method [inline-methods] */
    public LzHtV yFlnvGrD() {
        return this.rIHX3;
    }

    public final void f65E22u() {
        if (lAA5v0F()) {
            return;
        }
        l7N8t();
        jwHWK().pXVfQS().aaT6EaG();
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int gOqrBax(int i10) {
        return jwHWK().jQ1un5PA(i10);
    }

    @Override // androidx.compose.ui.node.DrXCNOo9, androidx.compose.ui.layout.CuakH3s9
    public void k3b39g5(long j10, float f10, Function1 function1) {
        super.k3b39g5(j10, f10, function1);
        f65E22u();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public int leZeY(androidx.compose.ui.layout.MY3jR mY3jR) {
        YcaGN ycaGNLfkSI = lfkSI();
        if (ycaGNLfkSI != null) {
            return ycaGNLfkSI.leZeY(mY3jR);
        }
        Integer num = (Integer) mtvoSHYx().wtGiK9b().get(mY3jR);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public YcaGN lfkSI() {
        return this.rVVCuD;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    @Override // androidx.compose.ui.node.DrXCNOo9
    public void m9CVKvQy(DrXCNOo9.XbU7b xbU7b, long j10, JmXmcSi jmXmcSi, boolean z10, boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (xbU7b.zDWsfFRp(jwHWK())) {
            if (bx8pGa(j10)) {
                z12 = z11;
            } else {
                if (z10) {
                    float fOuycaSm = ouycaSm(j10, nuVNgEgU());
                    if (!Float.isInfinite(fOuycaSm) && !Float.isNaN(fOuycaSm)) {
                        z12 = false;
                    }
                }
                z12 = z11;
            }
            z13 = true;
        } else {
            z12 = z11;
        }
        if (z13) {
            int i10 = jmXmcSi.gmzPK;
            androidx.compose.runtime.collection.AAnYcst aAnYcstPIeOLUO0 = jwHWK().pIeOLUO0();
            int iBsO5Vo = aAnYcstPIeOLUO0.bsO5Vo();
            if (iBsO5Vo > 0) {
                Object[] objArrOyaOvpOs = aAnYcstPIeOLUO0.oyaOvpOs();
                int i11 = iBsO5Vo - 1;
                do {
                    EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i11];
                    if (eY5bX.bsO5Vo()) {
                        xbU7b.eLbhX59K(eY5bX, j10, jmXmcSi, z10, z12);
                        if (!jmXmcSi.nyeBEo()) {
                            i11--;
                        } else {
                            if (!jmXmcSi.c1pvtY()) {
                                break;
                            }
                            jmXmcSi.eLbhX59K();
                            i11--;
                        }
                    } else {
                        i11--;
                    }
                } while (i11 >= 0);
            }
            jmXmcSi.gmzPK = i10;
        }
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public void mbqfW() {
        if (lfkSI() == null) {
            ovlLw(new AAnYcst());
        }
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int oFBLnx7(int i10) {
        return jwHWK().yeAakhkZ(i10);
    }

    public void ovlLw(YcaGN ycaGN) {
        this.rVVCuD = ycaGN;
    }

    @Override // androidx.compose.ui.node.DrXCNOo9
    public void p9kPGd(androidx.compose.ui.graphics.Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8) {
        PNhZ1c pNhZ1cAXYSYCVY = I1KGSb0S.aXYSYCVY(jwHWK());
        androidx.compose.runtime.collection.AAnYcst aAnYcstPIeOLUO0 = jwHWK().pIeOLUO0();
        int iBsO5Vo = aAnYcstPIeOLUO0.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstPIeOLUO0.oyaOvpOs();
            int i10 = 0;
            do {
                EY5bX eY5bX = (EY5bX) objArrOyaOvpOs[i10];
                if (eY5bX.bsO5Vo()) {
                    eY5bX.gA0EO(wg91SLQ, rfq3aa8);
                }
                i10++;
            } while (i10 < iBsO5Vo);
        }
        if (pNhZ1cAXYSYCVY.getShowLayoutBounds()) {
            ahxwvx7(wg91SLQ, pLwVUFgf);
        }
    }

    @Override // androidx.compose.ui.layout.QChIE25g
    public androidx.compose.ui.layout.CuakH3s9 pIeOLUO0(long j10) {
        if (xtQACAHT()) {
            YcaGN ycaGNLfkSI = lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
            j10 = ycaGNLfkSI.m8rcW6();
        }
        pe41HzYS(j10);
        androidx.compose.runtime.collection.AAnYcst aAnYcstCNOKsX = jwHWK().cNOKsX();
        int iBsO5Vo = aAnYcstCNOKsX.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcstCNOKsX.oyaOvpOs();
            int i10 = 0;
            do {
                ((EY5bX) objArrOyaOvpOs[i10]).pXVfQS().rJZoEBN(EY5bX.W7Cnq5.NotUsed);
                i10++;
            } while (i10 < iBsO5Vo);
        }
        sisiEl(jwHWK().zlPyDfl().mo12measure3p2s80s(this, jwHWK().d3penA(), j10));
        sgsBv();
        return this;
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int zgyCN88q(int i10) {
        return jwHWK().nCkWf(i10);
    }
}
