package androidx.compose.foundation.text;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7egvu {
    public androidx.compose.ui.layout.Jg4Z0Io9 aXYSYCVY;
    public androidx.compose.ui.layout.Jg4Z0Io9 eLbhX59K;
    public final androidx.compose.ui.text.QLaNltKD eszJ2B0a;

    public B7egvu(androidx.compose.ui.text.QLaNltKD qLaNltKD, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10) {
        this.eszJ2B0a = qLaNltKD;
        this.aXYSYCVY = jg4Z0Io9;
        this.eLbhX59K = jg4Z0Io10;
    }

    public static /* synthetic */ int ivfTYNl(B7egvu b7egvu, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return b7egvu.zDWsfFRp(j10, z10);
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean dUI84(long j10) {
        long jZPJpxWz = zPJpxWz(eszJ2B0a(j10));
        int iJAM6dcNA = this.eszJ2B0a.jAM6dcNA(fu36n3.W7Cnq5.uYRSwDm(jZPJpxWz));
        return fu36n3.W7Cnq5.uTIfLNK0(jZPJpxWz) >= this.eszJ2B0a.rtsRj(iJAM6dcNA) && fu36n3.W7Cnq5.uTIfLNK0(jZPJpxWz) <= this.eszJ2B0a.oyaOvpOs(iJAM6dcNA);
    }

    public final androidx.compose.ui.layout.Jg4Z0Io9 eLbhX59K() {
        return this.aXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final long eszJ2B0a(long j10) {
        fu36n3.HicDZW hicDZWEszJ2B0a;
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9 = this.aXYSYCVY;
        if (jg4Z0Io9 == null) {
            hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        } else {
            if (jg4Z0Io9.oyaOvpOs()) {
                androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10 = this.eLbhX59K;
                hicDZWEszJ2B0a = null;
                if (jg4Z0Io10 != null) {
                    hicDZWEszJ2B0a = androidx.compose.ui.layout.Jg4Z0Io9.fk0tr(jg4Z0Io10, jg4Z0Io9, false, 2, null);
                }
            } else {
                hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
            }
            if (hicDZWEszJ2B0a == null) {
                hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
            }
        }
        return Db8eU7XV.aXYSYCVY(j10, hicDZWEszJ2B0a);
    }

    public final void oZ7qYn(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.eLbhX59K = jg4Z0Io9;
    }

    public final androidx.compose.ui.text.QLaNltKD osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final long qLLw0g(long j10) {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9;
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10 = this.aXYSYCVY;
        if (jg4Z0Io10 == null) {
            return j10;
        }
        if (!jg4Z0Io10.oyaOvpOs()) {
            jg4Z0Io10 = null;
        }
        if (jg4Z0Io10 == null || (jg4Z0Io9 = this.eLbhX59K) == null) {
            return j10;
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io11 = jg4Z0Io9.oyaOvpOs() ? jg4Z0Io9 : null;
        return jg4Z0Io11 == null ? j10 : jg4Z0Io11.bzHsCEa(jg4Z0Io10, j10);
    }

    public final void rjljd6i(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.aXYSYCVY = jg4Z0Io9;
    }

    public final int zDWsfFRp(long j10, boolean z10) {
        if (z10) {
            j10 = eszJ2B0a(j10);
        }
        return this.eszJ2B0a.c1pvtY(zPJpxWz(j10));
    }

    public final long zPJpxWz(long j10) {
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9;
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10 = this.aXYSYCVY;
        if (jg4Z0Io10 == null) {
            return j10;
        }
        if (!jg4Z0Io10.oyaOvpOs()) {
            jg4Z0Io10 = null;
        }
        if (jg4Z0Io10 == null || (jg4Z0Io9 = this.eLbhX59K) == null) {
            return j10;
        }
        androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io11 = jg4Z0Io9.oyaOvpOs() ? jg4Z0Io9 : null;
        return jg4Z0Io11 == null ? j10 : jg4Z0Io10.bzHsCEa(jg4Z0Io11, j10);
    }

    public /* synthetic */ B7egvu(androidx.compose.ui.text.QLaNltKD qLaNltKD, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(qLaNltKD, (i10 & 2) != 0 ? null : jg4Z0Io9, (i10 & 4) != 0 ? null : jg4Z0Io10);
    }
}
