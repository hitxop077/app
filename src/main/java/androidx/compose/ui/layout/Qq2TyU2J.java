package androidx.compose.ui.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J implements Jg4Z0Io9 {
    public final androidx.compose.ui.node.YcaGN njNibPNp;

    public Qq2TyU2J(androidx.compose.ui.node.YcaGN ycaGN) {
        this.njNibPNp = ycaGN;
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long aXYSYCVY() {
        androidx.compose.ui.node.YcaGN ycaGN = this.njNibPNp;
        return fxz8mb.O5Z56VT6.eszJ2B0a(ycaGN.yeAakhkZ(), ycaGN.sxIF4R1());
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long akPTh9t(long j10) {
        return fu36n3.W7Cnq5.jAM6dcNA(eszJ2B0a().akPTh9t(j10), eLbhX59K());
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public void baBvqf(Jg4Z0Io9 jg4Z0Io9, float[] fArr) {
        eszJ2B0a().baBvqf(jg4Z0Io9, fArr);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long bzHsCEa(Jg4Z0Io9 jg4Z0Io9, long j10) {
        return gA0EO(jg4Z0Io9, j10, true);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long eImdmIyv(long j10) {
        return eszJ2B0a().eImdmIyv(fu36n3.W7Cnq5.jAM6dcNA(j10, eLbhX59K()));
    }

    public final long eLbhX59K() {
        androidx.compose.ui.node.YcaGN ycaGNEszJ2B0a = AfGFIA.eszJ2B0a(this.njNibPNp);
        Jg4Z0Io9 jg4Z0Io9IH2Sq1o7 = ycaGNEszJ2B0a.iH2Sq1o7();
        fu36n3.W7Cnq5.MY3jR mY3jR = fu36n3.W7Cnq5.aXYSYCVY;
        return fu36n3.W7Cnq5.rJCQt16(bzHsCEa(jg4Z0Io9IH2Sq1o7, mY3jR.eLbhX59K()), eszJ2B0a().bzHsCEa(ycaGNEszJ2B0a.lJEvO(), mY3jR.eLbhX59K()));
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long egsKh(long j10) {
        return eszJ2B0a().egsKh(fu36n3.W7Cnq5.jAM6dcNA(j10, eLbhX59K()));
    }

    public final androidx.compose.ui.node.DrXCNOo9 eszJ2B0a() {
        return this.njNibPNp.lJEvO();
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public fu36n3.HicDZW f4bPf(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        return eszJ2B0a().f4bPf(jg4Z0Io9, z10);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long gA0EO(Jg4Z0Io9 jg4Z0Io9, long j10, boolean z10) {
        if (!(jg4Z0Io9 instanceof Qq2TyU2J)) {
            androidx.compose.ui.node.YcaGN ycaGNEszJ2B0a = AfGFIA.eszJ2B0a(this.njNibPNp);
            return fu36n3.W7Cnq5.jAM6dcNA(gA0EO(ycaGNEszJ2B0a.nTsRtF9(), j10, z10), ycaGNEszJ2B0a.lJEvO().iH2Sq1o7().gA0EO(jg4Z0Io9, fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K(), z10));
        }
        androidx.compose.ui.node.YcaGN ycaGN = ((Qq2TyU2J) jg4Z0Io9).njNibPNp;
        ycaGN.lJEvO().b1ka9();
        androidx.compose.ui.node.YcaGN ycaGNLfkSI = eszJ2B0a().aJzbOa5L(ycaGN.lJEvO()).lfkSI();
        if (ycaGNLfkSI != null) {
            long jUTIfLNK0 = fxz8mb.SFMiYa.uTIfLNK0(fxz8mb.SFMiYa.uYRSwDm(ycaGN.kwniG(ycaGNLfkSI, !z10), fxz8mb.U080F.zDWsfFRp(j10)), this.njNibPNp.kwniG(ycaGNLfkSI, !z10));
            return fu36n3.GU39Hcg.eszJ2B0a(fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0), fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0));
        }
        androidx.compose.ui.node.YcaGN ycaGNEszJ2B0a2 = AfGFIA.eszJ2B0a(ycaGN);
        long jUYRSwDm = fxz8mb.SFMiYa.uYRSwDm(fxz8mb.SFMiYa.uYRSwDm(ycaGN.kwniG(ycaGNEszJ2B0a2, !z10), ycaGNEszJ2B0a2.pYrsb()), fxz8mb.U080F.zDWsfFRp(j10));
        androidx.compose.ui.node.YcaGN ycaGNEszJ2B0a3 = AfGFIA.eszJ2B0a(this.njNibPNp);
        long jUTIfLNK1 = fxz8mb.SFMiYa.uTIfLNK0(jUYRSwDm, fxz8mb.SFMiYa.uYRSwDm(this.njNibPNp.kwniG(ycaGNEszJ2B0a3, !z10), ycaGNEszJ2B0a3.pYrsb()));
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK1), fxz8mb.SFMiYa.qLLw0g(jUTIfLNK1));
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9E6rmnLZn = ycaGNEszJ2B0a3.lJEvO().e6rmnLZn();
        Intrinsics.checkNotNull(drXCNOo9E6rmnLZn);
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9E6rmnLZn2 = ycaGNEszJ2B0a2.lJEvO().e6rmnLZn();
        Intrinsics.checkNotNull(drXCNOo9E6rmnLZn2);
        return drXCNOo9E6rmnLZn.gA0EO(drXCNOo9E6rmnLZn2, jEszJ2B0a, z10);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public boolean oyaOvpOs() {
        return eszJ2B0a().oyaOvpOs();
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public void rCZ0V(float[] fArr) {
        eszJ2B0a().rCZ0V(fArr);
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long sVizei(long j10) {
        return eszJ2B0a().sVizei(fu36n3.W7Cnq5.jAM6dcNA(j10, eLbhX59K()));
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public Jg4Z0Io9 ydGaB1bU() {
        androidx.compose.ui.node.YcaGN ycaGNLfkSI;
        if (!oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.DrXCNOo9 drXCNOo9E6rmnLZn = eszJ2B0a().jwHWK().yRhi0ouT().e6rmnLZn();
        if (drXCNOo9E6rmnLZn == null || (ycaGNLfkSI = drXCNOo9E6rmnLZn.lfkSI()) == null) {
            return null;
        }
        return ycaGNLfkSI.iH2Sq1o7();
    }

    @Override // androidx.compose.ui.layout.Jg4Z0Io9
    public long yxejkub(long j10) {
        return fu36n3.W7Cnq5.jAM6dcNA(eszJ2B0a().yxejkub(j10), eLbhX59K());
    }
}
