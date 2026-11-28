package androidx.compose.ui.node;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN extends QLaNltKD implements androidx.compose.ui.layout.QChIE25g {
    public androidx.compose.ui.layout.O0DWnU kEFka3;
    public Map lw3QOa;
    public final DrXCNOo9 sRtu3PUY;
    public long ytgMq = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
    public final androidx.compose.ui.layout.Qq2TyU2J qLTwSRg = new androidx.compose.ui.layout.Qq2TyU2J(this);
    public final Map nhkrxQ = new LinkedHashMap();

    public YcaGN(DrXCNOo9 drXCNOo9) {
        this.sRtu3PUY = drXCNOo9;
    }

    public AAnYcst aaT6EaG() {
        AAnYcst aAnYcstWtGiK9b = this.sRtu3PUY.jwHWK().bzHsCEa().wtGiK9b();
        Intrinsics.checkNotNull(aAnYcstWtGiK9b);
        return aAnYcstWtGiK9b;
    }

    public abstract int ax4dV(int i10);

    public final int cS1hSU(androidx.compose.ui.layout.MY3jR mY3jR) {
        Integer num = (Integer) this.nhkrxQ.get(mY3jR);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    public final void eGN7m5(long j10) {
        kYt7w(fxz8mb.SFMiYa.uYRSwDm(j10, xAepMXB()));
    }

    public void eeGvX4e(long j10) {
        this.ytgMq = j10;
    }

    public abstract int gOqrBax(int i10);

    public void gUh8W() {
        mdZSo().oyaOvpOs();
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.sRtu3PUY.getDensity();
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return this.sRtu3PUY.getLayoutDirection();
    }

    public final Map hOufK() {
        return this.nhkrxQ;
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.sRtu3PUY.hdY4U1I();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public androidx.compose.ui.layout.Jg4Z0Io9 iH2Sq1o7() {
        return this.qLTwSRg;
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public QLaNltKD jAMNa31d() {
        DrXCNOo9 drXCNOo9RoOlr = this.sRtu3PUY.roOlr();
        if (drXCNOo9RoOlr != null) {
            return drXCNOo9RoOlr.lfkSI();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.QLaNltKD, androidx.compose.ui.node.BgOcqi
    public EY5bX jwHWK() {
        return this.sRtu3PUY.jwHWK();
    }

    @Override // androidx.compose.ui.layout.CuakH3s9
    public final void k3b39g5(long j10, float f10, Function1 function1) {
        kYt7w(j10);
        if (lAA5v0F()) {
            return;
        }
        gUh8W();
    }

    public final void kYt7w(long j10) {
        if (!fxz8mb.SFMiYa.rjljd6i(pYrsb(), j10)) {
            eeGvX4e(j10);
            UjGBKKw.MY3jR mY3jREgsKh = jwHWK().bzHsCEa().egsKh();
            if (mY3jREgsKh != null) {
                mY3jREgsKh.zY0gbzI();
            }
            kHUok5hr(this.sRtu3PUY);
        }
        if (xaBTL6e()) {
            return;
        }
        tLvuDX9(mdZSo());
    }

    public final long kwniG(YcaGN ycaGN, boolean z10) {
        long jEszJ2B0a = fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a();
        YcaGN ycaGNLfkSI = this;
        while (!Intrinsics.areEqual(ycaGNLfkSI, ycaGN)) {
            if (!ycaGNLfkSI.fxjjp3L() || !z10) {
                jEszJ2B0a = fxz8mb.SFMiYa.uYRSwDm(jEszJ2B0a, ycaGNLfkSI.pYrsb());
            }
            DrXCNOo9 drXCNOo9E6rmnLZn = ycaGNLfkSI.sRtu3PUY.e6rmnLZn();
            Intrinsics.checkNotNull(drXCNOo9E6rmnLZn);
            ycaGNLfkSI = drXCNOo9E6rmnLZn.lfkSI();
            Intrinsics.checkNotNull(ycaGNLfkSI);
        }
        return jEszJ2B0a;
    }

    public final DrXCNOo9 lJEvO() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public void lRish() {
        k3b39g5(pYrsb(), 0.0f, null);
    }

    public final long m8rcW6() {
        return ixFdeR();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public androidx.compose.ui.layout.O0DWnU mdZSo() {
        androidx.compose.ui.layout.O0DWnU o0DWnU = this.kEFka3;
        if (o0DWnU != null) {
            return o0DWnU;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public QLaNltKD n40GqHTQ() {
        DrXCNOo9 drXCNOo9E6rmnLZn = this.sRtu3PUY.e6rmnLZn();
        if (drXCNOo9E6rmnLZn != null) {
            return drXCNOo9E6rmnLZn.lfkSI();
        }
        return null;
    }

    @Override // androidx.compose.ui.node.QLaNltKD, androidx.compose.ui.layout.NUIvmoc
    public boolean nCkWf() {
        return true;
    }

    public final androidx.compose.ui.layout.Qq2TyU2J nTsRtF9() {
        return this.qLTwSRg;
    }

    public abstract int oFBLnx7(int i10);

    @Override // androidx.compose.ui.layout.YcaGN, androidx.compose.ui.layout.Gyx10a
    public Object osx7Pl0E() {
        return this.sRtu3PUY.osx7Pl0E();
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public long pYrsb() {
        return this.ytgMq;
    }

    public final long rJZoEBN() {
        return fxz8mb.O5Z56VT6.eszJ2B0a(yeAakhkZ(), sxIF4R1());
    }

    public final void uGNMI(androidx.compose.ui.layout.O0DWnU o0DWnU) {
        Unit unit;
        Map map;
        if (o0DWnU != null) {
            iQJlO(fxz8mb.O5Z56VT6.eszJ2B0a(o0DWnU.getWidth(), o0DWnU.getHeight()));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            iQJlO(fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a());
        }
        if (!Intrinsics.areEqual(this.kEFka3, o0DWnU) && o0DWnU != null && ((((map = this.lw3QOa) != null && !map.isEmpty()) || !o0DWnU.jAM6dcNA().isEmpty()) && !Intrinsics.areEqual(o0DWnU.jAM6dcNA(), this.lw3QOa))) {
            aaT6EaG().jAM6dcNA().uTIfLNK0();
            Map linkedHashMap = this.lw3QOa;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.lw3QOa = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(o0DWnU.jAM6dcNA());
        }
        this.kEFka3 = o0DWnU;
    }

    @Override // androidx.compose.ui.node.QLaNltKD
    public boolean vBYu1() {
        return this.kEFka3 != null;
    }

    public abstract int zgyCN88q(int i10);
}
