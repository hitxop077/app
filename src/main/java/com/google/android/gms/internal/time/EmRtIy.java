package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EmRtIy extends EcP69 {
    public final XVd5q aXYSYCVY;
    public final XVd5q eLbhX59K;
    public final int ivfTYNl;
    public final int[] zDWsfFRp;

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    public /* synthetic */ EmRtIy(XVd5q xVd5q, XVd5q xVd5q2, SUkpKn2 sUkpKn2) {
        super(null);
        this.aXYSYCVY = xVd5q;
        this.eLbhX59K = xVd5q2;
        int iEszJ2B0a = xVd5q2.eszJ2B0a();
        C5n1dZn.eLbhX59K(iEszJ2B0a <= 28, "metadata size too large");
        int[] iArr = new int[iEszJ2B0a];
        this.zDWsfFRp = iArr;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < iArr.length) {
            MkXy0K3 mkXy0K3Rjljd6i = rjljd6i(i10);
            long jELbhX59K = mkXy0K3Rjljd6i.eLbhX59K() | j10;
            if (jELbhX59K == j10) {
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        i12 = -1;
                        break;
                    } else if (mkXy0K3Rjljd6i.equals(rjljd6i(iArr[i12] & 31))) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 != -1) {
                    iArr[i12] = mkXy0K3Rjljd6i.rjljd6i() ? iArr[i12] | (1 << (i10 + 4)) : i10;
                } else {
                    iArr[i11] = i10;
                    i11++;
                }
            } else {
                iArr[i11] = i10;
                i11++;
            }
            i10++;
            j10 = jELbhX59K;
        }
        this.ivfTYNl = i11;
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final Set aXYSYCVY() {
        return new ZwLPSrZ(this);
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final void eLbhX59K(Pjwub pjwub, Object obj) {
        for (int i10 = 0; i10 < this.ivfTYNl; i10++) {
            int i11 = this.zDWsfFRp[i10];
            MkXy0K3 mkXy0K3Rjljd6i = rjljd6i(i11 & 31);
            if (mkXy0K3Rjljd6i.rjljd6i()) {
                pjwub.aXYSYCVY(mkXy0K3Rjljd6i, new TYys0Y(this, mkXy0K3Rjljd6i, i11, null), obj);
            } else {
                pjwub.eszJ2B0a(mkXy0K3Rjljd6i, mkXy0K3Rjljd6i.ivfTYNl(zPJpxWz(i11)), obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.EcP69
    public final int eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final MkXy0K3 rjljd6i(int i10) {
        XVd5q xVd5q = this.aXYSYCVY;
        int iEszJ2B0a = xVd5q.eszJ2B0a();
        return i10 >= iEszJ2B0a ? this.eLbhX59K.aXYSYCVY(i10 - iEszJ2B0a) : xVd5q.aXYSYCVY(i10);
    }

    public final Object zPJpxWz(int i10) {
        XVd5q xVd5q = this.aXYSYCVY;
        int iEszJ2B0a = xVd5q.eszJ2B0a();
        return i10 >= iEszJ2B0a ? this.eLbhX59K.zDWsfFRp(i10 - iEszJ2B0a) : xVd5q.zDWsfFRp(i10);
    }
}
