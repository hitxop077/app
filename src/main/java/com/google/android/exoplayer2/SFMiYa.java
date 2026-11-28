package com.google.android.exoplayer2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa implements MHwrO {
    public final FgkUs1.LNd998w eszJ2B0a = new FgkUs1.LNd998w();

    public final long ajI4U() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            return -9223372036854775807L;
        }
        return fgkUs1RrOpSI.jAM6dcNA(baBvqf(), this.eszJ2B0a).dUI84();
    }

    public final void asrpyB(long j10) {
        long jCeTXybVl = ceTXybVl() + j10;
        long jAXYSYCVY = aXYSYCVY();
        if (jAXYSYCVY != -9223372036854775807L) {
            jCeTXybVl = Math.min(jCeTXybVl, jAXYSYCVY);
        }
        rjljd6i(Math.max(jCeTXybVl, 0L));
    }

    public final void ax4dV() {
        int iYRhi0ouT = yRhi0ouT();
        if (iYRhi0ouT != -1) {
            zgyCN88q(iYRhi0ouT);
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void cn2fu() {
        asrpyB(-e13FQ6());
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean d3penA() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        return !fgkUs1RrOpSI.n84TFkA9() && fgkUs1RrOpSI.jAM6dcNA(baBvqf(), this.eszJ2B0a).rjljd6i();
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void egsKh() {
        asrpyB(wtGiK9b());
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void eszJ2B0a() {
        ydGaB1bU(false);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void f4bPf(int i10) {
        mTWLV(i10, i10 + 1);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean fIz14cTt() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        return !fgkUs1RrOpSI.n84TFkA9() && fgkUs1RrOpSI.jAM6dcNA(baBvqf(), this.eszJ2B0a).dNE3s;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean gA0EO() {
        return oZ7qYn() == 3 && sMxPLer() && sVizei() == 0;
    }

    public final int iQPti() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            return -1;
        }
        return fgkUs1RrOpSI.mTWLV(baBvqf(), rCZ0V(), supclA());
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean jAM6dcNA() {
        return yRhi0ouT() != -1;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean jdF33N() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        return !fgkUs1RrOpSI.n84TFkA9() && fgkUs1RrOpSI.jAM6dcNA(baBvqf(), this.eszJ2B0a).pz7TsV;
    }

    public final void k1RnCK1W() {
        int iIQPti = iQPti();
        if (iIQPti != -1) {
            zgyCN88q(iIQPti);
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void kOOHmYh(HUx1xD hUx1xD) {
        pIeOLUO0(Collections.singletonList(hUx1xD));
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final int myMyVU() {
        return rrOpSI().oyaOvpOs();
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean oqgjooY() {
        return iQPti() != -1;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final boolean oyaOvpOs(int i10) {
        return jNLC3lHE().eLbhX59K(i10);
    }

    public final void pGHyP() {
        zgyCN88q(baBvqf());
    }

    public final void pIeOLUO0(List list) {
        uYRSwDm(list, true);
    }

    public final int rCZ0V() {
        int iFk0tr = fk0tr();
        if (iFk0tr == 1) {
            return 0;
        }
        return iFk0tr;
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void rjljd6i(long j10) {
        bzHsCEa(baBvqf(), j10);
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void sgXstV() {
        if (rrOpSI().n84TFkA9() || qLLw0g()) {
            return;
        }
        boolean zOqgjooY = oqgjooY();
        if (d3penA() && !jdF33N()) {
            if (zOqgjooY) {
                k1RnCK1W();
            }
        } else if (!zOqgjooY || ceTXybVl() > eImdmIyv()) {
            rjljd6i(0L);
        } else {
            k1RnCK1W();
        }
    }

    public final int yRhi0ouT() {
        FgkUs1 fgkUs1RrOpSI = rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            return -1;
        }
        return fgkUs1RrOpSI.rjljd6i(baBvqf(), rCZ0V(), supclA());
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void yiLiUsMh() {
        if (rrOpSI().n84TFkA9() || qLLw0g()) {
            return;
        }
        if (jAM6dcNA()) {
            ax4dV();
        } else if (d3penA() && fIz14cTt()) {
            pGHyP();
        }
    }

    @Override // com.google.android.exoplayer2.MHwrO
    public final void zDWsfFRp() {
        ydGaB1bU(true);
    }

    public final void zgyCN88q(int i10) {
        bzHsCEa(i10, -9223372036854775807L);
    }
}
